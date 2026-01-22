.class public final Lgpd;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field private static final a:Llph;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lfmf;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lgpd;->a:Llph;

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

.method public static a(Ljava/lang/String;)Landroid/content/res/AssetFileDescriptor;
    .locals 7

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/high16 v1, 0x10000000

    .line 7
    .line 8
    :try_start_0
    invoke-static {v0, v1}, Landroid/os/ParcelFileDescriptor;->open(Ljava/io/File;I)Landroid/os/ParcelFileDescriptor;

    .line 9
    .line 10
    .line 11
    move-result-object v0
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    :goto_0
    move-object v2, v0

    .line 13
    goto :goto_1

    .line 14
    :catch_0
    move-exception v1

    .line 15
    sget-object v2, Lgpd;->a:Llph;

    .line 16
    .line 17
    invoke-virtual {v2}, Llns;->h()Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Llpe;

    .line 22
    .line 23
    invoke-interface {v2, v1}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Llpe;

    .line 28
    .line 29
    const-string v2, "openFileDescriptorOrNull"

    .line 30
    .line 31
    const/16 v3, 0x39

    .line 32
    .line 33
    const-string v4, "com/google/android/apps/miphone/aiai/textclassifier/model/common/AssetFileDescriptorOpener"

    .line 34
    .line 35
    const-string v5, "AssetFileDescriptorOpener.java"

    .line 36
    .line 37
    invoke-interface {v1, v4, v2, v3, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Llpe;

    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const-string v2, "[AssetFileDescriptorOpener]: Failed to open file at %s"

    .line 48
    .line 49
    invoke-interface {v1, v2, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    const/4 v0, 0x0

    .line 53
    goto :goto_0

    .line 54
    :goto_1
    if-eqz v2, :cond_0

    .line 55
    .line 56
    new-instance p0, Landroid/content/res/AssetFileDescriptor;

    .line 57
    .line 58
    const-wide/16 v3, 0x0

    .line 59
    .line 60
    invoke-virtual {v2}, Landroid/os/ParcelFileDescriptor;->getStatSize()J

    .line 61
    .line 62
    .line 63
    move-result-wide v5

    .line 64
    move-object v1, p0

    .line 65
    invoke-direct/range {v1 .. v6}, Landroid/content/res/AssetFileDescriptor;-><init>(Landroid/os/ParcelFileDescriptor;JJ)V

    .line 66
    .line 67
    .line 68
    invoke-static {p0}, Lmig;->a(Landroid/content/res/AssetFileDescriptor;)Lmig;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    return-object p0

    .line 73
    :cond_0
    new-instance v0, Ljava/io/FileNotFoundException;

    .line 74
    .line 75
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    const-string v1, "[AssetFileDescriptorOpener]: getAssetFileDescriptorFromPath: Model file: %s was not found."

    .line 80
    .line 81
    invoke-static {v1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    invoke-direct {v0, p0}, Ljava/io/FileNotFoundException;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    throw v0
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

.method public static b(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)Landroid/content/res/AssetFileDescriptor;
    .locals 5

    .line 1
    const-string v0, "getModelAssetFileDescriptorFromBackup"

    .line 2
    .line 3
    const-string v1, "com/google/android/apps/miphone/aiai/textclassifier/model/common/AssetFileDescriptorOpener"

    .line 4
    .line 5
    const-string v2, "AssetFileDescriptorOpener.java"

    .line 6
    .line 7
    :try_start_0
    sget-object v3, Lgpd;->a:Llph;

    .line 8
    .line 9
    invoke-virtual {v3}, Llpf;->l()Lloq;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    const/16 v4, 0x46

    .line 14
    .line 15
    invoke-interface {v3, v1, v0, v4, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    check-cast v3, Llpe;

    .line 20
    .line 21
    const-string v4, "[AssetFileDescriptorOpener]: getModelAssetFileDescriptorFromBackup: Loads backup model from: %s."

    .line 22
    .line 23
    invoke-interface {v3, v4, p0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    const-string v3, "com.google.android.ext.services"

    .line 27
    .line 28
    const/4 v4, 0x0

    .line 29
    invoke-virtual {p2, v3, v4}, Landroid/content/Context;->createPackageContext(Ljava/lang/String;I)Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-virtual {p2}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-virtual {p2, p0}, Landroid/content/res/AssetManager;->openFd(Ljava/lang/String;)Landroid/content/res/AssetFileDescriptor;

    .line 38
    .line 39
    .line 40
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    return-object p0

    .line 42
    :catch_0
    sget-object p2, Lgpd;->a:Llph;

    .line 43
    .line 44
    invoke-virtual {p2}, Llns;->h()Lloq;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    check-cast p2, Llpe;

    .line 49
    .line 50
    const/16 v3, 0x4e

    .line 51
    .line 52
    invoke-interface {p2, v1, v0, v3, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    check-cast p2, Llpe;

    .line 57
    .line 58
    const-string v0, "[AssetFileDescriptorOpener]: getModelAssetFileDescriptorFromBackup: Error while getting com.google.android.ext.services context, or model path: %s was not found. Trying to get model from: %s."

    .line 59
    .line 60
    invoke-interface {p2, v0, p0, p1}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    invoke-static {p1}, Lgpd;->a(Ljava/lang/String;)Landroid/content/res/AssetFileDescriptor;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    return-object p0
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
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
.end method
