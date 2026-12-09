#ifndef _CR_ASSERT_H
#define _CR_ASSERT_H
#include <stdio.h>
#include <stdlib.h>
#define assert(e) ((e) ? (void)0 : (fprintf(stderr, "Assertion failed: %s (line %d)\n", #e, __LINE__), abort()))
#endif
