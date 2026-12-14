#!/usr/bin/env bash

BROWSER=$1
ENVIRONMENT=$2

#sbt clean -Dbrowser="${BROWSER:=chrome}" -Denvironment="${ENVIRONMENT:=local}" -Dbrowser.option.headless=true -Dbrowser.bidi=false -Dbrowser.usePreviousVersion=true -Dsecurity.assessment=false test testReport
sbt clean -Dbrowser="${BROWSER:=chrome}" -Denvironment="${ENVIRONMENT:=local}" -Dbrowser.option.headless=true -Dbrowser.bidi=false -Ddebug=false -Dfine=true  -Dbrowser.logging=false -Ddriver.logging=false -Dperformance.logging=false -Dbrowser.bidi.jserrors=false -Dbrowser.bidi.console=false -Dbrowser.usePreviousVersion=false -Dbrowser.version=152 -Dsecurity.assessment=false test testReport



# To run only tests tagged with 'ExampleTaggedTest', use the following sbt command:
#sbt clean -Dbrowser="${BROWSER:=chrome}" -Denvironment="${ENVIRONMENT:=local}" -Dsecurity.assessment=false "testOnly uk.gov.hmrc.ui.specs.* -- -n ExampleTaggedTest" testReport