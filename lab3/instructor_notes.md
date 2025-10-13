

explain how the motors have relative encoders built in
explore the output of an absolute encoder
explain modulo operator - use yardstick example

```
    private Double previousError = 0.0;

    var Kp = 0.01;
    var Kd = 0.01;

    // set point is 135
    var currentError = angle - 135;
    var dError = currentError - previousError;

    var u = Kp * currentError + Kd * dError;
    u = MathUtil.clamp( u, -1.0, 1.0 );
    turnMotor.set(u);
```