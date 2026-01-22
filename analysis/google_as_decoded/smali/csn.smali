.class public final synthetic Lcsn;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcsn;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcsn;->a:Ljava/lang/Object;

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
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    iget v0, p0, Lcsn;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    const-string v2, "com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl"

    .line 7
    .line 8
    const-string v3, "CaptionsResourceManagerImpl.java"

    .line 9
    .line 10
    if-eq v0, v1, :cond_1

    .line 11
    .line 12
    check-cast p1, Lcsy;

    .line 13
    .line 14
    iget-object v0, p1, Lcsy;->a:Ljava/lang/String;

    .line 15
    .line 16
    const-string v1, "langid"

    .line 17
    .line 18
    filled-new-array {v1}, [Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-static {v0, v1}, Lj$/nio/file/Path$-CC;->of(Ljava/lang/String;[Ljava/lang/String;)Lj$/nio/file/Path;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const/4 v1, 0x0

    .line 27
    new-array v1, v1, [Lj$/nio/file/LinkOption;

    .line 28
    .line 29
    invoke-static {v0, v1}, Lj$/nio/file/Files;->isDirectory(Lj$/nio/file/Path;[Lj$/nio/file/LinkOption;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    const-string v1, "getModelInfoWithLangIdDirectory"

    .line 34
    .line 35
    if-nez v0, :cond_0

    .line 36
    .line 37
    sget-object p0, Lcsz;->a:Llph;

    .line 38
    .line 39
    invoke-virtual {p0}, Llpf;->l()Lloq;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    const/16 p1, 0x11d

    .line 44
    .line 45
    invoke-interface {p0, v2, v1, p1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    check-cast p0, Llpe;

    .line 50
    .line 51
    const-string p1, "getModelInfoWithLangIdDirectory(): lang-id is not supported"

    .line 52
    .line 53
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    goto :goto_0

    .line 61
    :cond_0
    iget-object p0, p0, Lcsn;->a:Ljava/lang/Object;

    .line 62
    .line 63
    sget-object v0, Lcsz;->a:Llph;

    .line 64
    .line 65
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    const/16 v4, 0x120

    .line 70
    .line 71
    invoke-interface {v0, v2, v1, v4, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Llpe;

    .line 76
    .line 77
    iget v1, p1, Lcsy;->b:I

    .line 78
    .line 79
    const-string v2, "getModelInfoWithLangIdDirectory(): model version with lang-id is: %s"

    .line 80
    .line 81
    invoke-interface {v0, v2, v1}, Llpe;->t(Ljava/lang/String;I)V

    .line 82
    .line 83
    .line 84
    check-cast p0, Lcsz;

    .line 85
    .line 86
    invoke-virtual {p0, p1}, Lcsz;->i(Lcsy;)Ldzn;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    invoke-static {p0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    :goto_0
    return-object p0

    .line 95
    :cond_1
    check-cast p1, Lcsy;

    .line 96
    .line 97
    sget-object v0, Lcsz;->a:Llph;

    .line 98
    .line 99
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    check-cast v0, Llpe;

    .line 104
    .line 105
    const-string v1, "getAsrModelInfo"

    .line 106
    .line 107
    const/16 v4, 0xf0

    .line 108
    .line 109
    invoke-interface {v0, v2, v1, v4, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    check-cast v0, Llpe;

    .line 114
    .line 115
    iget v1, p1, Lcsy;->b:I

    .line 116
    .line 117
    const-string v2, "getAsrModelInfo(): model version is: %s"

    .line 118
    .line 119
    invoke-interface {v0, v2, v1}, Llpe;->t(Ljava/lang/String;I)V

    .line 120
    .line 121
    .line 122
    iget-object p0, p0, Lcsn;->a:Ljava/lang/Object;

    .line 123
    .line 124
    check-cast p0, Lcsz;

    .line 125
    .line 126
    invoke-virtual {p0, p1}, Lcsz;->i(Lcsy;)Ldzn;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    return-object p0

    .line 131
    :cond_2
    check-cast p1, Ljava/lang/Void;

    .line 132
    .line 133
    sget-object p1, Lcsz;->a:Llph;

    .line 134
    .line 135
    iget-object p0, p0, Lcsn;->a:Ljava/lang/Object;

    .line 136
    .line 137
    return-object p0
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
