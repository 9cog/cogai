.class final Lcbo;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Lcbp;

.field private final synthetic b:I


# direct methods
.method public constructor <init>(Lcbp;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcbo;->b:I

    .line 2
    .line 3
    iput-object p1, p0, Lcbo;->a:Lcbp;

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
.method public final a(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    iget p0, p0, Lcbo;->b:I

    .line 2
    .line 3
    const-string v0, "onFailure"

    .line 4
    .line 5
    const-string v1, "SimpleStorageLogger.java"

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcbp;->a:Llph;

    .line 10
    .line 11
    invoke-virtual {p0}, Llpf;->l()Lloq;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-interface {p0, p1}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Llpe;

    .line 20
    .line 21
    const-string p1, "com/google/android/apps/miphone/aiai/autofill/supervision/impl/SimpleStorageLogger$1"

    .line 22
    .line 23
    const/16 v2, 0x40

    .line 24
    .line 25
    invoke-interface {p0, p1, v0, v2, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Llpe;

    .line 30
    .line 31
    const-string p1, "Logging to Simple Storage failed."

    .line 32
    .line 33
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    sget-object p0, Lcbp;->a:Llph;

    .line 38
    .line 39
    invoke-virtual {p0}, Llpf;->l()Lloq;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-interface {p0, p1}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    check-cast p0, Llpe;

    .line 48
    .line 49
    const-string p1, "com/google/android/apps/miphone/aiai/autofill/supervision/impl/SimpleStorageLogger$2"

    .line 50
    .line 51
    const/16 v2, 0x58

    .line 52
    .line 53
    invoke-interface {p0, p1, v0, v2, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    check-cast p0, Llpe;

    .line 58
    .line 59
    const-string p1, "Registering or unregistering populations failed."

    .line 60
    .line 61
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    return-void
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final synthetic b(Ljava/lang/Object;)V
    .locals 4

    .line 1
    iget p0, p0, Lcbo;->b:I

    .line 2
    .line 3
    const-string v0, "onSuccess"

    .line 4
    .line 5
    const-string v1, "SimpleStorageLogger.java"

    .line 6
    .line 7
    if-eqz p0, :cond_1

    .line 8
    .line 9
    check-cast p1, Ljava/lang/Boolean;

    .line 10
    .line 11
    sget-object p0, Lcbp;->a:Llph;

    .line 12
    .line 13
    invoke-virtual {p0}, Llpf;->l()Lloq;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const-string v2, "com/google/android/apps/miphone/aiai/autofill/supervision/impl/SimpleStorageLogger$1"

    .line 18
    .line 19
    const/16 v3, 0x36

    .line 20
    .line 21
    invoke-interface {p0, v2, v0, v3, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Llpe;

    .line 26
    .line 27
    const-string v0, "Logging to Simple Storage succeeded. Data written: %b."

    .line 28
    .line 29
    invoke-interface {p0, v0, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    if-eqz p0, :cond_0

    .line 37
    .line 38
    sget-object p0, Lheq;->jB:Lheq;

    .line 39
    .line 40
    invoke-static {p0}, Lnzn;->N(Lheq;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    return-void

    .line 44
    :cond_1
    check-cast p1, Ljava/lang/Integer;

    .line 45
    .line 46
    const-string p0, "com/google/android/apps/miphone/aiai/autofill/supervision/impl/SimpleStorageLogger$2"

    .line 47
    .line 48
    if-eqz p1, :cond_2

    .line 49
    .line 50
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-lez p1, :cond_2

    .line 55
    .line 56
    sget-object p1, Lcbp;->a:Llph;

    .line 57
    .line 58
    invoke-virtual {p1}, Llpf;->l()Lloq;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    const/16 v2, 0x4d

    .line 63
    .line 64
    invoke-interface {p1, p0, v0, v2, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    check-cast p0, Llpe;

    .line 69
    .line 70
    const-string p1, "Registering Autofill SimplStorage population during init"

    .line 71
    .line 72
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    sget-object p0, Lheq;->jB:Lheq;

    .line 76
    .line 77
    invoke-static {p0}, Lnzn;->N(Lheq;)V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :cond_2
    sget-object p1, Lcbp;->a:Llph;

    .line 82
    .line 83
    invoke-virtual {p1}, Llpf;->l()Lloq;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    const/16 v2, 0x51

    .line 88
    .line 89
    invoke-interface {p1, p0, v0, v2, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    check-cast p0, Llpe;

    .line 94
    .line 95
    const-string p1, "Unregistering Autofill SimplStorage population during init"

    .line 96
    .line 97
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    sget-object p0, Lheq;->jB:Lheq;

    .line 101
    .line 102
    invoke-static {p0}, Lnzn;->M(Lheq;)V

    .line 103
    .line 104
    .line 105
    return-void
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
