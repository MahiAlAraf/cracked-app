cmake_minimum_required(VERSION 3.18)
project(crun C)

# TinyCC is compiled as a single source file and runs C programs inside the app.
add_library(crun SHARED crun.c tcc/libtcc.c)
target_include_directories(crun PRIVATE tcc)
target_compile_definitions(crun PRIVATE ONE_SOURCE=1 TCC_TARGET_ARM64=1)
target_compile_options(crun PRIVATE -Wno-everything -O2)
target_link_libraries(crun m dl log)
