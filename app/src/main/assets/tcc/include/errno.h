#ifndef _CR_ERRNO_H
#define _CR_ERRNO_H
int *__errno(void);
#define errno (*__errno())
#define ENOENT 2
#define EINVAL 22
#define ERANGE 34
#endif
