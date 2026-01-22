.class final Ldlm;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ldiu;


# instance fields
.field final synthetic a:Ldlo;

.field private final synthetic b:I


# direct methods
.method public constructor <init>(Ldlo;I)V
    .locals 0

    .line 1
    iput p2, p0, Ldlm;->b:I

    .line 2
    .line 3
    iput-object p1, p0, Ldlm;->a:Ldlo;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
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
.method public final a()V
    .locals 5

    .line 1
    iget v0, p0, Ldlm;->b:I

    .line 2
    .line 3
    const-string v1, "onForcedHide"

    .line 4
    .line 5
    const-string v2, "CaptionsUserInterfaceManagerImpl.java"

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object p0, Ldlo;->a:Llph;

    .line 10
    .line 11
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Llpe;

    .line 16
    .line 17
    const-string v0, "com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsUserInterfaceManagerImpl$1"

    .line 18
    .line 19
    const/16 v3, 0x145

    .line 20
    .line 21
    invoke-interface {p0, v0, v1, v3, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Llpe;

    .line 26
    .line 27
    const-string v0, "ConfirmationDialogVisibilityManager::onForcedHide() (unexpected event, ignoring)"

    .line 28
    .line 29
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    sget-object v0, Ldlo;->a:Llph;

    .line 34
    .line 35
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Llpe;

    .line 40
    .line 41
    const-string v3, "com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsUserInterfaceManagerImpl$VisibilityCallback"

    .line 42
    .line 43
    const/16 v4, 0x27a

    .line 44
    .line 45
    invoke-interface {v0, v3, v1, v4, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    check-cast v0, Llpe;

    .line 50
    .line 51
    const-string v1, "VisibilityCallback::onForcedHide()"

    .line 52
    .line 53
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, Ldlm;->a:Ldlo;

    .line 57
    .line 58
    invoke-virtual {v0}, Ldlo;->m()V

    .line 59
    .line 60
    .line 61
    iget-object p0, p0, Ldlm;->a:Ldlo;

    .line 62
    .line 63
    iget v0, p0, Ldlo;->g:I

    .line 64
    .line 65
    const/4 v1, 0x1

    .line 66
    if-ne v0, v1, :cond_1

    .line 67
    .line 68
    return-void

    .line 69
    :cond_1
    iget-object p0, p0, Ldlo;->d:Ldca;

    .line 70
    .line 71
    const/4 v0, 0x0

    .line 72
    invoke-interface {p0, v0}, Ldca;->c(Z)V

    .line 73
    .line 74
    .line 75
    return-void
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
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
.end method

.method public final b()V
    .locals 5

    .line 1
    iget v0, p0, Ldlm;->b:I

    .line 2
    .line 3
    const-string v1, "onHide"

    .line 4
    .line 5
    const-string v2, "CaptionsUserInterfaceManagerImpl.java"

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Ldlo;->a:Llph;

    .line 10
    .line 11
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Llpe;

    .line 16
    .line 17
    const-string v3, "com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsUserInterfaceManagerImpl$1"

    .line 18
    .line 19
    const/16 v4, 0x137

    .line 20
    .line 21
    invoke-interface {v0, v3, v1, v4, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Llpe;

    .line 26
    .line 27
    const-string v1, "ConfirmationDialogVisibilityManager::onHide()"

    .line 28
    .line 29
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    new-instance v0, Ldlk;

    .line 33
    .line 34
    invoke-direct {v0, p0}, Ldlk;-><init>(Ldlm;)V

    .line 35
    .line 36
    .line 37
    invoke-static {v0}, Ldor;->a(Ljava/lang/Runnable;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_0
    sget-object v0, Ldlo;->a:Llph;

    .line 42
    .line 43
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Llpe;

    .line 48
    .line 49
    const-string v3, "com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsUserInterfaceManagerImpl$VisibilityCallback"

    .line 50
    .line 51
    const/16 v4, 0x273

    .line 52
    .line 53
    invoke-interface {v0, v3, v1, v4, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    check-cast v0, Llpe;

    .line 58
    .line 59
    const-string v1, "VisibilityCallback::onHide()"

    .line 60
    .line 61
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, Ldlm;->a:Ldlo;

    .line 65
    .line 66
    invoke-virtual {v0}, Ldlo;->m()V

    .line 67
    .line 68
    .line 69
    iget-object p0, p0, Ldlm;->a:Ldlo;

    .line 70
    .line 71
    iget-object p0, p0, Ldlo;->d:Ldca;

    .line 72
    .line 73
    const/4 v0, 0x0

    .line 74
    invoke-interface {p0, v0}, Ldca;->c(Z)V

    .line 75
    .line 76
    .line 77
    return-void
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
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
.end method

.method public final c()V
    .locals 6

    .line 1
    iget v0, p0, Ldlm;->b:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const-string v2, "onShow"

    .line 5
    .line 6
    const-string v3, "CaptionsUserInterfaceManagerImpl.java"

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    sget-object v0, Ldlo;->a:Llph;

    .line 11
    .line 12
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Llpe;

    .line 17
    .line 18
    const/16 v4, 0x128

    .line 19
    .line 20
    const-string v5, "com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsUserInterfaceManagerImpl$1"

    .line 21
    .line 22
    invoke-interface {v0, v5, v2, v4, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Llpe;

    .line 27
    .line 28
    const-string v4, "ConfirmationDialogVisibilityManager::onShow()"

    .line 29
    .line 30
    invoke-interface {v0, v4}, Llpe;->s(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Ldlm;->a:Ldlo;

    .line 34
    .line 35
    iget-boolean v0, v0, Ldlo;->m:Z

    .line 36
    .line 37
    if-nez v0, :cond_0

    .line 38
    .line 39
    sget-object p0, Ldlo;->a:Llph;

    .line 40
    .line 41
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    check-cast p0, Llpe;

    .line 46
    .line 47
    const/16 v0, 0x12b

    .line 48
    .line 49
    invoke-interface {p0, v5, v2, v0, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    check-cast p0, Llpe;

    .line 54
    .line 55
    const-string v0, "ConfirmationDialogVisibilityManager::onShow(): Illegal state. Cannot show CallConfirmationDialog when the stream is closed."

    .line 56
    .line 57
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_0
    iget-object p0, p0, Ldlm;->a:Ldlo;

    .line 62
    .line 63
    iget-object p0, p0, Ldlo;->d:Ldca;

    .line 64
    .line 65
    invoke-interface {p0, v1}, Ldca;->c(Z)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_1
    sget-object v0, Ldlo;->a:Llph;

    .line 70
    .line 71
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Llpe;

    .line 76
    .line 77
    const-string v4, "com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsUserInterfaceManagerImpl$VisibilityCallback"

    .line 78
    .line 79
    const/16 v5, 0x26c

    .line 80
    .line 81
    invoke-interface {v0, v4, v2, v5, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    check-cast v0, Llpe;

    .line 86
    .line 87
    const-string v2, "VisibilityCallback::onShow()"

    .line 88
    .line 89
    invoke-interface {v0, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    iget-object v0, p0, Ldlm;->a:Ldlo;

    .line 93
    .line 94
    iget-object v0, v0, Ldlo;->b:Ldkd;

    .line 95
    .line 96
    sget-object v2, Ldkc;->b:Ldkc;

    .line 97
    .line 98
    invoke-virtual {v0, v2}, Ldkd;->e(Ldkc;)V

    .line 99
    .line 100
    .line 101
    iget-object p0, p0, Ldlm;->a:Ldlo;

    .line 102
    .line 103
    iget-object p0, p0, Ldlo;->d:Ldca;

    .line 104
    .line 105
    invoke-interface {p0, v1}, Ldca;->c(Z)V

    .line 106
    .line 107
    .line 108
    return-void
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
.end method
