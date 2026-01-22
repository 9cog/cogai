.class final Lakc;
.super Logp;
.source "PG"

# interfaces
.implements Lofi;


# instance fields
.field final synthetic a:Lakd;


# direct methods
.method public constructor <init>(Lakd;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lakc;->a:Lakd;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Logp;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 10

    .line 1
    iget-object v0, p0, Lakc;->a:Lakd;

    .line 2
    .line 3
    iget-object v3, v0, Lakd;->b:Ljava/lang/String;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v3, :cond_0

    .line 7
    .line 8
    iget-boolean v2, v0, Lakd;->d:Z

    .line 9
    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    iget-object v0, v0, Lakd;->a:Landroid/content/Context;

    .line 13
    .line 14
    new-instance v2, Ljava/io/File;

    .line 15
    .line 16
    const-string v3, "context"

    .line 17
    .line 18
    invoke-static {v0, v3}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/content/Context;->getNoBackupFilesDir()Ljava/io/File;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v3, "context.noBackupFilesDir"

    .line 26
    .line 27
    invoke-static {v0, v3}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    iget-object v3, p0, Lakc;->a:Lakd;

    .line 31
    .line 32
    iget-object v3, v3, Lakd;->b:Ljava/lang/String;

    .line 33
    .line 34
    invoke-direct {v2, v0, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lakc;->a:Lakd;

    .line 38
    .line 39
    new-instance v9, Lakb;

    .line 40
    .line 41
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    new-instance v6, Lndp;

    .line 46
    .line 47
    invoke-direct {v6, v1, v1}, Lndp;-><init>([S[B)V

    .line 48
    .line 49
    .line 50
    iget-object v1, p0, Lakc;->a:Lakd;

    .line 51
    .line 52
    iget-object v7, v1, Lakd;->c:Lajn;

    .line 53
    .line 54
    iget-object v4, v0, Lakd;->a:Landroid/content/Context;

    .line 55
    .line 56
    iget-boolean v8, v1, Lakd;->e:Z

    .line 57
    .line 58
    move-object v3, v9

    .line 59
    invoke-direct/range {v3 .. v8}, Lakb;-><init>(Landroid/content/Context;Ljava/lang/String;Lndp;Lajn;Z)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    iget-object v2, v0, Lakd;->a:Landroid/content/Context;

    .line 64
    .line 65
    new-instance v9, Lakb;

    .line 66
    .line 67
    new-instance v4, Lndp;

    .line 68
    .line 69
    invoke-direct {v4, v1, v1}, Lndp;-><init>([S[B)V

    .line 70
    .line 71
    .line 72
    iget-object v0, p0, Lakc;->a:Lakd;

    .line 73
    .line 74
    iget-object v5, v0, Lakd;->c:Lajn;

    .line 75
    .line 76
    iget-boolean v6, v0, Lakd;->e:Z

    .line 77
    .line 78
    move-object v1, v9

    .line 79
    invoke-direct/range {v1 .. v6}, Lakb;-><init>(Landroid/content/Context;Ljava/lang/String;Lndp;Lajn;Z)V

    .line 80
    .line 81
    .line 82
    :goto_0
    iget-object p0, p0, Lakc;->a:Lakd;

    .line 83
    .line 84
    iget-boolean p0, p0, Lakd;->f:Z

    .line 85
    .line 86
    invoke-virtual {v9, p0}, Lakb;->setWriteAheadLoggingEnabled(Z)V

    .line 87
    .line 88
    .line 89
    return-object v9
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
