JAVA_HOME ?= /opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home
export JAVA_HOME

.PHONY: build clean

build:
	./gradlew buildPlugin

clean:
	./gradlew clean

rebuild: clean build