.class final Lhto;
.super Landroid/hardware/camera2/CameraCaptureSession$StateCallback;
.source "PG"


# instance fields
.field final synthetic a:Lhts;

.field private final b:Landroid/hardware/camera2/CaptureRequest;


# direct methods
.method public constructor <init>(Lhts;Landroid/hardware/camera2/CaptureRequest;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lhto;->a:Lhts;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/hardware/camera2/CameraCaptureSession$StateCallback;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lhto;->b:Landroid/hardware/camera2/CaptureRequest;

    .line 7
    .line 8
    return-void
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method


# virtual methods
.method public final onConfigureFailed(Landroid/hardware/camera2/CameraCaptureSession;)V
    .locals 3

    .line 1
    sget-object p0, Lhts;->g:Llph;

    .line 2
    .line 3
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Llpe;

    .line 8
    .line 9
    const-string p1, "onConfigureFailed"

    .line 10
    .line 11
    const/16 v0, 0x125

    .line 12
    .line 13
    const-string v1, "com/google/android/libraries/gaze/camera/CameraCapturerImpl$CameraCaptureSessionCallback"

    .line 14
    .line 15
    const-string v2, "CameraCapturerImpl.java"

    .line 16
    .line 17
    invoke-interface {p0, v1, p1, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Llpe;

    .line 22
    .line 23
    const-string p1, "Camera config Failed."

    .line 24
    .line 25
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    return-void
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final onConfigured(Landroid/hardware/camera2/CameraCaptureSession;)V
    .locals 7

    .line 1
    const-string v0, "onConfigured"

    .line 2
    .line 3
    const-string v1, "com/google/android/libraries/gaze/camera/CameraCapturerImpl$CameraCaptureSessionCallback"

    .line 4
    .line 5
    const-string v2, "CameraCapturerImpl.java"

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    sget-object p0, Lhts;->g:Llph;

    .line 10
    .line 11
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Llpe;

    .line 16
    .line 17
    const/16 p1, 0x111

    .line 18
    .line 19
    invoke-interface {p0, v1, v0, p1, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Llpe;

    .line 24
    .line 25
    const-string p1, "cameraCaptureSession is null"

    .line 26
    .line 27
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    :try_start_0
    new-instance v3, Lhtq;

    .line 32
    .line 33
    iget-object v4, p0, Lhto;->a:Lhts;

    .line 34
    .line 35
    invoke-direct {v3, v4}, Lhtq;-><init>(Lhts;)V

    .line 36
    .line 37
    .line 38
    sget-boolean v4, Lhts;->h:Z

    .line 39
    .line 40
    if-eqz v4, :cond_1

    .line 41
    .line 42
    iget-object v4, p0, Lhto;->a:Lhts;

    .line 43
    .line 44
    iget-object v4, v4, Lhts;->j:Ljava/util/concurrent/Executor;

    .line 45
    .line 46
    iget-object p0, p0, Lhto;->b:Landroid/hardware/camera2/CaptureRequest;

    .line 47
    .line 48
    invoke-virtual {p1, p0, v4, v3}, Landroid/hardware/camera2/CameraCaptureSession;->setSingleRepeatingRequest(Landroid/hardware/camera2/CaptureRequest;Ljava/util/concurrent/Executor;Landroid/hardware/camera2/CameraCaptureSession$CaptureCallback;)I

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    iget-object p0, p0, Lhto;->b:Landroid/hardware/camera2/CaptureRequest;

    .line 53
    .line 54
    const/4 v4, 0x0

    .line 55
    invoke-virtual {p1, p0, v3, v4}, Landroid/hardware/camera2/CameraCaptureSession;->setRepeatingRequest(Landroid/hardware/camera2/CaptureRequest;Landroid/hardware/camera2/CameraCaptureSession$CaptureCallback;Landroid/os/Handler;)I

    .line 56
    .line 57
    .line 58
    :goto_0
    sget-object p0, Lhts;->g:Llph;

    .line 59
    .line 60
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    check-cast p0, Llpe;

    .line 65
    .line 66
    const/16 p1, 0x11d

    .line 67
    .line 68
    invoke-interface {p0, v1, v0, p1, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    check-cast p0, Llpe;

    .line 73
    .line 74
    const-string p1, "Created preview session."

    .line 75
    .line 76
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/hardware/camera2/CameraAccessException; {:try_start_0 .. :try_end_0} :catch_0

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :catch_0
    move-exception p0

    .line 81
    move-object v6, p0

    .line 82
    sget-object p0, Lhts;->g:Llph;

    .line 83
    .line 84
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    const-string v3, "onConfigured"

    .line 89
    .line 90
    const/16 v4, 0x11f

    .line 91
    .line 92
    const-string v1, "Lost arbitration - can\'t open the camera."

    .line 93
    .line 94
    const-string v2, "com/google/android/libraries/gaze/camera/CameraCapturerImpl$CameraCaptureSessionCallback"

    .line 95
    .line 96
    const-string v5, "CameraCapturerImpl.java"

    .line 97
    .line 98
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 99
    .line 100
    .line 101
    return-void
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method
