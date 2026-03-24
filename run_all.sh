#!/bin/sh
# run_all.sh -- Compile and run every design pattern Demo in this project.
#
# Usage:
#   ./run_all.sh               # compile + run all 15 patterns
#   ./run_all.sh creational    # run only creational patterns
#   ./run_all.sh structural    # run only structural patterns
#   ./run_all.sh behavioral    # run only behavioral patterns
#   ./run_all.sh singleton     # run a single named pattern
#
# Requirements: JDK 14+

SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
SRC_DIR="$SCRIPT_DIR/src"
BIN_DIR="$SCRIPT_DIR/bin"

RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
CYAN='\033[0;36m'
BOLD='\033[1m'
NC='\033[0m'

ALL_PATTERNS="creational/singleton creational/factory creational/builder creational/abstractfactory creational/prototype structural/adapter structural/facade structural/decorator structural/proxy structural/composite behavioral/observer behavioral/strategy behavioral/command behavioral/templatemethod behavioral/chainofresponsibility"

passed=0
failed=0
failed_names=""

run_pattern() {
    rp="$1"
    cat_name="$(echo "$rp" | cut -d/ -f1)"
    pat_name="$(echo "$rp" | cut -d/ -f2)"
    pkg="${cat_name}.${pat_name}"
    cls="${pkg}.Demo"
    dir="$SRC_DIR/$rp"

    printf "\n${YELLOW}${BOLD}---- %s -> %s${NC}\n" "$rp" "$cls"

    if [ ! -d "$dir" ]; then
        printf "${RED}  ERROR: directory not found: %s${NC}\n" "$dir"
        failed=$((failed+1))
        failed_names="$failed_names $rp"
        return
    fi

    printf "  Compiling...\n"
    if javac -sourcepath "$SRC_DIR" -d "$BIN_DIR" "$dir"/*.java 2>&1; then
        printf "  Running: %s\n" "$cls"
        printf "${GREEN}  ------------------------------------------${NC}\n"
        if java -cp "$BIN_DIR" "$cls" 2>&1; then
            printf "${GREEN}  PASS${NC}\n"
            passed=$((passed+1))
        else
            printf "${RED}  FAIL (runtime error)${NC}\n"
            failed=$((failed+1))
            failed_names="$failed_names $rp"
        fi
    else
        printf "${RED}  FAIL (compile error)${NC}\n"
        failed=$((failed+1))
        failed_names="$failed_names $rp"
    fi
}

filter="${1:-}"
selected=""
for p in $ALL_PATTERNS; do
    b="$(basename "$p")"
    d="$(dirname "$p")"
    if [ -z "$filter" ] || [ "$d" = "$filter" ] || [ "$b" = "$filter" ] || [ "$p" = "$filter" ]; then
        selected="$selected $p"
    fi
done

if [ -z "$selected" ]; then
    printf "${RED}No patterns matched '%s'.${NC}\nAvailable:\n" "$filter"
    for p in $ALL_PATTERNS; do printf "  %s\n" "$p"; done
    exit 1
fi

cnt="$(echo "$selected" | wc -w | tr -d ' ')"

printf "\n${CYAN}${BOLD}============================================================${NC}\n"
printf "${CYAN}${BOLD}   Java Design Patterns -- Demo Runner${NC}\n"
printf "${CYAN}${BOLD}============================================================${NC}\n"
printf "  Java:     %s\n" "$(java -version 2>&1 | head -1)"
printf "  Compiler: %s\n" "$(javac -version 2>&1)"
printf "  Patterns: %s selected\n" "$cnt"

mkdir -p "$BIN_DIR"

for p in $selected; do
    run_pattern "$p"
done

printf "\n${CYAN}${BOLD}============================================================${NC}\n"
printf "${CYAN}${BOLD}   Summary${NC}\n"
printf "${CYAN}${BOLD}============================================================${NC}\n"
printf "  Passed: %s\n" "$passed"
if [ "$failed" -gt 0 ]; then
    printf "${RED}  Failed: %s  [ %s ]${NC}\n" "$failed" "$failed_names"
    exit 1
fi
printf "${GREEN}${BOLD}  All %s patterns ran successfully!${NC}\n\n" "$passed"
