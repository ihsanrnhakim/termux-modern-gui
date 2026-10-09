cmake_minimum_required(VERSION 3.22.1)
project(termux_shared)

add_library(local-socket SHARED
    local-socket.cpp
)

find_library(log-lib log)
target_link_libraries(local-socket ${log-lib})
