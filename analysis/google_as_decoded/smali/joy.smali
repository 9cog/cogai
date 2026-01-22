.class final Ljoy;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Ljava/lang/Object;

.field private final synthetic b:I


# direct methods
.method public constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Ljoy;->b:I

    .line 2
    .line 3
    iput-object p1, p0, Ljoy;->a:Ljava/lang/Object;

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
    .locals 4

    .line 1
    iget v0, p0, Ljoy;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Ljoy;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Ljpb;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljpb;->d()V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    instance-of v0, p1, Ljava/util/concurrent/CancellationException;

    .line 14
    .line 15
    const-string v1, "onFailure"

    .line 16
    .line 17
    const-string v2, "com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackPopulator$2"

    .line 18
    .line 19
    const-string v3, "ZipfileLanguagePackPopulator.java"

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    sget-object p1, Ljpb;->a:Llph;

    .line 24
    .line 25
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Llpe;

    .line 30
    .line 31
    const/16 v0, 0xd3

    .line 32
    .line 33
    invoke-interface {p1, v2, v1, v0, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    check-cast p1, Llpe;

    .line 38
    .line 39
    iget-object p0, p0, Ljoy;->a:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p0, Ljkw;

    .line 42
    .line 43
    invoke-static {p0}, Ljpb;->c(Ljkw;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iget-object p0, p0, Ljkw;->f:Lkzi;

    .line 48
    .line 49
    invoke-virtual {p0}, Lkzi;->b()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    check-cast p0, Ljkv;

    .line 54
    .line 55
    iget-object p0, p0, Ljkv;->a:Ljava/lang/String;

    .line 56
    .line 57
    const-string v1, "Updated Language pack task cancelled for \'%s\' from location: %s"

    .line 58
    .line 59
    invoke-interface {p1, v1, v0, p0}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_1
    sget-object v0, Ljpb;->a:Llph;

    .line 64
    .line 65
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    check-cast v0, Llpe;

    .line 70
    .line 71
    invoke-interface {v0, p1}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    check-cast p1, Llpe;

    .line 76
    .line 77
    const/16 v0, 0xd7

    .line 78
    .line 79
    invoke-interface {p1, v2, v1, v0, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    check-cast p1, Llpe;

    .line 84
    .line 85
    iget-object p0, p0, Ljoy;->a:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast p0, Ljkw;

    .line 88
    .line 89
    invoke-static {p0}, Ljpb;->c(Ljkw;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    iget-object p0, p0, Ljkw;->f:Lkzi;

    .line 94
    .line 95
    invoke-virtual {p0}, Lkzi;->b()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    check-cast p0, Ljkv;

    .line 100
    .line 101
    iget-object p0, p0, Ljkv;->a:Ljava/lang/String;

    .line 102
    .line 103
    const-string v1, "Failed to add file group for \'%s\' from location: %s"

    .line 104
    .line 105
    invoke-interface {p1, v1, v0, p0}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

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

.method public final synthetic b(Ljava/lang/Object;)V
    .locals 4

    .line 1
    iget v0, p0, Ljoy;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Ljava/lang/Void;

    .line 6
    .line 7
    iget-object p0, p0, Ljoy;->a:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p0, Ljpb;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljpb;->d()V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    check-cast p1, Ljava/lang/Boolean;

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    const-string v0, "onSuccess"

    .line 22
    .line 23
    const-string v1, "com/google/android/libraries/speech/modeldownload/languagepacks/zipfile/ZipfileLanguagePackPopulator$2"

    .line 24
    .line 25
    const-string v2, "ZipfileLanguagePackPopulator.java"

    .line 26
    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    sget-object p1, Ljpb;->a:Llph;

    .line 30
    .line 31
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Llpe;

    .line 36
    .line 37
    const/16 v3, 0xc5

    .line 38
    .line 39
    invoke-interface {p1, v1, v0, v3, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Llpe;

    .line 44
    .line 45
    iget-object p0, p0, Ljoy;->a:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p0, Ljkw;

    .line 48
    .line 49
    invoke-static {p0}, Ljpb;->c(Ljkw;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    iget-object p0, p0, Ljkw;->f:Lkzi;

    .line 54
    .line 55
    invoke-virtual {p0}, Lkzi;->b()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    check-cast p0, Ljkv;

    .line 60
    .line 61
    iget-object p0, p0, Ljkv;->a:Ljava/lang/String;

    .line 62
    .line 63
    const-string v1, "Updated file group for group \'%s\' from location: %s"

    .line 64
    .line 65
    invoke-interface {p1, v1, v0, p0}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_1
    sget-object p1, Ljpb;->a:Llph;

    .line 70
    .line 71
    invoke-virtual {p1}, Llns;->g()Lloq;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    check-cast p1, Llpe;

    .line 76
    .line 77
    const/16 v3, 0xc9

    .line 78
    .line 79
    invoke-interface {p1, v1, v0, v3, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    check-cast p1, Llpe;

    .line 84
    .line 85
    iget-object p0, p0, Ljoy;->a:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast p0, Ljkw;

    .line 88
    .line 89
    invoke-static {p0}, Ljpb;->c(Ljkw;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    iget-object p0, p0, Ljkw;->f:Lkzi;

    .line 94
    .line 95
    invoke-virtual {p0}, Lkzi;->b()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    check-cast p0, Ljkv;

    .line 100
    .line 101
    iget-object p0, p0, Ljkv;->a:Ljava/lang/String;

    .line 102
    .line 103
    const-string v1, "Failed to add file group for \'%s\' from location: %s"

    .line 104
    .line 105
    invoke-interface {p1, v1, v0, p0}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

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
