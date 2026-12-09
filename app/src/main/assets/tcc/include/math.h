#ifndef _CR_MATH_H
#define _CR_MATH_H
#define M_PI 3.14159265358979323846
#define M_E 2.7182818284590452354
#define M_SQRT2 1.41421356237309504880
#define HUGE_VAL (1.0 / 0.0)
#define INFINITY (1.0f / 0.0f)
#define NAN (0.0f / 0.0f)
double sin(double); double cos(double); double tan(double);
double asin(double); double acos(double); double atan(double); double atan2(double, double);
double sinh(double); double cosh(double); double tanh(double);
double exp(double); double log(double); double log10(double); double log2(double);
double sqrt(double); double cbrt(double); double pow(double, double); double fabs(double);
double floor(double); double ceil(double); double round(double); double trunc(double);
double fmod(double, double); double hypot(double, double);
float sinf(float); float cosf(float); float sqrtf(float); float powf(float, float);
float fabsf(float); float floorf(float); float ceilf(float);
#endif
