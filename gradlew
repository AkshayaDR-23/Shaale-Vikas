#!/usr/bin/env bash

##############################################################################
##
##  Gradle start up script for UN*X
##
##############################################################################

# Add default JVM options here. You can also use JAVA_OPTS and GRADLE_OPTS to pass JVM options to this script.
defaultJvmOpts="-Xmx64m" "-Xms64m"

# Use the maximum available, or set MAX_FD != -1 to use that value.
MAX_FD="maximum"

warn() {
    echo "$*" >&2
}

die() {
    warn "$*"
    exit 1
}

# OS specific support (must be 'true' or 'false').
cygwin=false
msys=false
darwin=false
nonstop=false
case "$(uname)" in
  CYGWIN*)
    cygwin=true
    ;;
  Darwin*)
    darwin=true
    ;;
  MSYS*|MINGW*)
    msys=true
    ;;
  NONSTOP*)
    nonstop=true
    ;;
esac

CLASSPATH=$APP_HOME/gradle/wrapper/gradle-wrapper.jar

# Determine the Java command to use to start the JVM.
if [ -n "$JAVA_HOME" ]; then
    if [ -x "$JAVA_HOME/jre/bin/java" ]; then
        # For old JDK versions, the java binary is in the jre directory.
        JAVA_CMD="$JAVA_HOME/jre/bin/java"
    else
        JAVA_CMD="$JAVA_HOME/bin/java"
    fi
else
    JAVA_CMD="java"
fi

# Increase the maximum file descriptors if we can.
if [ "$cygwin" = "false" -a "$darwin" = "false" -a "$nonstop" = "false" ]; then
    MAX_FD_LIMIT=$(ulimit -H -n)
    if [ $? -eq 0 ]; then
        if [ "$MAX_FD" = "maximum" -o "$MAX_FD" = "max" ]; then
            ulimit -n "$MAX_FD_LIMIT"
        else
            ulimit -n "$MAX_FD"
        fi
    else
        warn "Could not query maximum file descriptor limit"
    fi
fi

# Collect all arguments for the java command, following the shell quoting and substitution rules
eval set -- "$DEFAULT_JVM_OPTS $JAVA_OPTS $GRADLE_OPTS \"-Dorg.gradle.appname=$APP_BASE_NAME\" -classpath \"$CLASSPATH\" org.gradle.wrapper.GradleWrapperMain \"$@\""

# by default we should be in the correct project dir, but we can't be sure
if [ -z "$APP_HOME" ]; then
    APP_HOME=$(cd "$(dirname "$0")/.." && pwd)
fi

# Start the JVM
exec "$JAVA_CMD" "$@"