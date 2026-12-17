# Builds the plugin jar against the installed IntelliJ, with the JDK it ships.
# The version lives in resources/META-INF/plugin.xml only.
#
#   make           build build/window-title.jar and updatePlugins.xml
#   make release   upload build/window-title.jar as GitHub release v<version>
#
# Updates in IntelliJ: Settings > Plugins > gear > Manage Plugin Repositories, add
#   https://raw.githubusercontent.com/scharf/intellij-window-title/main/updatePlugins.xml

IDE ?= /Applications/IntelliJ IDEA.app/Contents
JAVAC = "$(IDE)/jbr/Contents/Home/bin/javac"
CLASSPATH = $(IDE)/lib/*:$(IDE)/plugins/terminal/lib/*
REPO = scharf/intellij-window-title

PLUGIN_XML = resources/META-INF/plugin.xml
SOURCES = $(wildcard src/io/github/scharf/windowtitle/*.java)
VERSION = $(shell sed -n 's|.*<version>\(.*\)</version>.*|\1|p' $(PLUGIN_XML))
ID = $(shell sed -n 's|.*<id>\(.*\)</id>.*|\1|p' $(PLUGIN_XML))
SINCE = $(shell sed -n 's|.*since-build="\([^"]*\)".*|\1|p' $(PLUGIN_XML))
NAME = $(shell sed -n 's|.*<name>\(.*\)</name>.*|\1|p' $(PLUGIN_XML))

.PHONY: all
all: build/window-title.jar updatePlugins.xml

build/window-title.jar: $(SOURCES) $(PLUGIN_XML)
	\rm -r build 2>/dev/null || true
	mkdir -p build/classes/META-INF
	$(JAVAC) --release 21 -nowarn -cp "$(CLASSPATH)" -d build/classes $(SOURCES)
	cp $(PLUGIN_XML) build/classes/META-INF/
	cd build/classes && zip -qr ../window-title.jar .

updatePlugins.xml: $(PLUGIN_XML)
	printf '%s\n' \
	    '<plugins>' \
	    '    <plugin id="$(ID)" version="$(VERSION)"' \
	    '            url="https://github.com/$(REPO)/releases/download/v$(VERSION)/window-title.jar">' \
	    '        <name>$(NAME)</name>' \
	    '        <vendor url="https://github.com/$(REPO)">Michael Scharf</vendor>' \
	    '        <description><![CDATA[Shows the first line of <code>.idea/window-title</code> as the window title, and starts terminals in the project folder. <a href="https://github.com/$(REPO)">github.com/$(REPO)</a>]]></description>' \
	    '        <idea-version since-build="$(SINCE)"/>' \
	    '    </plugin>' \
	    '</plugins>' >$@

.PHONY: release
release: all
	gh release create v$(VERSION) build/window-title.jar --repo $(REPO) --title v$(VERSION) --notes "Window Title $(VERSION)"

.PHONY: clean
clean:
	\rm -r build
