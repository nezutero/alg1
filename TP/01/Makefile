MAIN   ?= tp1.Exe1
SRC    := $(shell find src -name '*.java')
TESTS  ?= $(subst /,.,$(patsubst src/test/%.java,%,$(shell find src/test -name '*Test.java')))
CP     := bin:lib/*
RLWRAP := $(shell command -v rlwrap 2>/dev/null)

.PHONY: build run debug test clean

build:
	@mkdir -p bin
	javac -g -cp "lib/*" -d bin $(SRC)

run: build
	java -cp "$(CP)" $(MAIN)

debug: build
	$(RLWRAP) jdb -sourcepath src/main:src/test -classpath "$(CP)" $(MAIN)

test: build
	java -cp "$(CP)" org.junit.runner.JUnitCore $(TESTS)

clean:
	rm -rf bin
