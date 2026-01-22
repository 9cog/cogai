.class public Lcom/google/android/apps/miphone/aiai/captions/ui/impl/multilang/ActivitiesLifecycleUpdateReceiver;
.super Ldmn;
.source "PG"


# static fields
.field private static final d:Llph;


# instance fields
.field public a:Lkbj;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcom/google/android/apps/miphone/aiai/captions/ui/impl/multilang/ActivitiesLifecycleUpdateReceiver;->d:Llph;

    .line 4
    .line 5
    return-void
    .line 6
    .line 7
    .line 8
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
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ldmn;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
    .line 5
    .line 6
    .line 7
    .line 8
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
.end method

.method private static final a(Landroid/content/Intent;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "extra_activity_name"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Lhgz;->ax(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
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
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 4

    .line 1
    iget-boolean v0, p0, Ldmn;->b:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_1

    .line 5
    .line 6
    iget-object v0, p0, Ldmn;->c:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iget-boolean v2, p0, Ldmn;->b:Z

    .line 10
    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    invoke-static {p1}, Logl;->Y(Landroid/content/Context;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Ldmh;

    .line 18
    .line 19
    invoke-interface {p1, p0}, Ldmh;->W(Lcom/google/android/apps/miphone/aiai/captions/ui/impl/multilang/ActivitiesLifecycleUpdateReceiver;)V

    .line 20
    .line 21
    .line 22
    iput-boolean v1, p0, Ldmn;->b:Z

    .line 23
    .line 24
    :cond_0
    monitor-exit v0

    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception p0

    .line 27
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    throw p0

    .line 29
    :cond_1
    :goto_0
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    if-nez p1, :cond_2

    .line 34
    .line 35
    sget-object p0, Lcom/google/android/apps/miphone/aiai/captions/ui/impl/multilang/ActivitiesLifecycleUpdateReceiver;->d:Llph;

    .line 36
    .line 37
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    check-cast p0, Llpe;

    .line 42
    .line 43
    const-string p1, "ActivitiesLifecycleUpdateReceiver.java"

    .line 44
    .line 45
    const-string p2, "com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/ActivitiesLifecycleUpdateReceiver"

    .line 46
    .line 47
    const-string v0, "onReceive"

    .line 48
    .line 49
    const/16 v1, 0x42

    .line 50
    .line 51
    invoke-interface {p0, p2, v0, v1, p1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    check-cast p0, Llpe;

    .line 56
    .line 57
    const-string p1, "unexpected null action received"

    .line 58
    .line 59
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_2
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    const v2, -0x5704c94f

    .line 68
    .line 69
    .line 70
    const/4 v3, 0x2

    .line 71
    if-eq v0, v2, :cond_5

    .line 72
    .line 73
    const v2, -0x38429f87

    .line 74
    .line 75
    .line 76
    if-eq v0, v2, :cond_4

    .line 77
    .line 78
    const v2, -0x377e4e3b

    .line 79
    .line 80
    .line 81
    if-eq v0, v2, :cond_3

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_3
    const-string v0, "com.google.android.apps.miphone.aiai.captions.SETTINGS_ACTIVITY_STOPPED"

    .line 85
    .line 86
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    if-eqz p1, :cond_6

    .line 91
    .line 92
    move p1, v3

    .line 93
    goto :goto_2

    .line 94
    :cond_4
    const-string v0, "com.google.android.apps.miphone.aiai.captions.SETTINGS_ACTIVITY_STARTED"

    .line 95
    .line 96
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    if-eqz p1, :cond_6

    .line 101
    .line 102
    move p1, v1

    .line 103
    goto :goto_2

    .line 104
    :cond_5
    const-string v0, "com.google.android.apps.miphone.aiai.translate.FIRST_TIME_USE"

    .line 105
    .line 106
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    if-eqz p1, :cond_6

    .line 111
    .line 112
    const/4 p1, 0x0

    .line 113
    goto :goto_2

    .line 114
    :cond_6
    :goto_1
    const/4 p1, -0x1

    .line 115
    :goto_2
    if-eqz p1, :cond_9

    .line 116
    .line 117
    if-eq p1, v1, :cond_8

    .line 118
    .line 119
    if-eq p1, v3, :cond_7

    .line 120
    .line 121
    sget-object p0, Lcom/google/android/apps/miphone/aiai/captions/ui/impl/multilang/ActivitiesLifecycleUpdateReceiver;->d:Llph;

    .line 122
    .line 123
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    check-cast p0, Llpe;

    .line 128
    .line 129
    const-string p1, "ActivitiesLifecycleUpdateReceiver.java"

    .line 130
    .line 131
    const-string p2, "com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/ActivitiesLifecycleUpdateReceiver"

    .line 132
    .line 133
    const-string v0, "onReceive"

    .line 134
    .line 135
    const/16 v1, 0x55

    .line 136
    .line 137
    invoke-interface {p0, p2, v0, v1, p1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    check-cast p0, Llpe;

    .line 142
    .line 143
    const-string p1, "unexpected action received"

    .line 144
    .line 145
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    return-void

    .line 149
    :cond_7
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/ui/impl/multilang/ActivitiesLifecycleUpdateReceiver;->a:Lkbj;

    .line 150
    .line 151
    invoke-virtual {p0}, Lkbj;->g()Ldki;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    invoke-static {p2}, Lcom/google/android/apps/miphone/aiai/captions/ui/impl/multilang/ActivitiesLifecycleUpdateReceiver;->a(Landroid/content/Intent;)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    invoke-interface {p0, p1}, Ldki;->i(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    return-void

    .line 163
    :cond_8
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/ui/impl/multilang/ActivitiesLifecycleUpdateReceiver;->a:Lkbj;

    .line 164
    .line 165
    invoke-virtual {p0}, Lkbj;->g()Ldki;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    invoke-static {p2}, Lcom/google/android/apps/miphone/aiai/captions/ui/impl/multilang/ActivitiesLifecycleUpdateReceiver;->a(Landroid/content/Intent;)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    invoke-interface {p0, p1}, Ldki;->h(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    return-void

    .line 177
    :cond_9
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/ui/impl/multilang/ActivitiesLifecycleUpdateReceiver;->a:Lkbj;

    .line 178
    .line 179
    invoke-virtual {p1}, Lkbj;->g()Ldki;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    invoke-interface {p1}, Ldki;->q()V

    .line 184
    .line 185
    .line 186
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/ui/impl/multilang/ActivitiesLifecycleUpdateReceiver;->a:Lkbj;

    .line 187
    .line 188
    invoke-virtual {p0}, Lkbj;->g()Ldki;

    .line 189
    .line 190
    .line 191
    move-result-object p0

    .line 192
    const-string p1, "TranslateBottomSheetActivity"

    .line 193
    .line 194
    invoke-interface {p0, p1}, Ldki;->i(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    return-void
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
.end method
