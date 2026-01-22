.class public final Lgvm;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Llph;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lfmg;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lgvm;->a:Llph;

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

.method public static a(Landroid/content/Context;)Z
    .locals 5

    .line 1
    sget-object v0, Lgvm;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "activeNetworkConnection"

    .line 10
    .line 11
    const/16 v2, 0x1c

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/translate/util/ConnectionUtils"

    .line 14
    .line 15
    const-string v4, "ConnectionUtils.java"

    .line 16
    .line 17
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    const-string v1, "activeNetworkConnection()."

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const-class v0, Landroid/net/ConnectivityManager;

    .line 29
    .line 30
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    check-cast p0, Landroid/net/ConnectivityManager;

    .line 35
    .line 36
    invoke-virtual {p0}, Landroid/net/ConnectivityManager;->getActiveNetwork()Landroid/net/Network;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    if-eqz p0, :cond_0

    .line 41
    .line 42
    const/4 p0, 0x1

    .line 43
    return p0

    .line 44
    :cond_0
    const/4 p0, 0x0

    .line 45
    return p0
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

.method public static b(Landroid/content/Context;)V
    .locals 7

    .line 1
    sget-object v0, Lgvm;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Llpe;

    .line 8
    .line 9
    const/16 v2, 0x65

    .line 10
    .line 11
    const-string v3, "com/google/android/apps/miphone/aiai/translate/util/ConnectionUtils"

    .line 12
    .line 13
    const-string v4, "maybeShowDownloadLanguageWithMobileConsent"

    .line 14
    .line 15
    const-string v5, "ConnectionUtils.java"

    .line 16
    .line 17
    invoke-interface {v1, v3, v4, v2, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Llpe;

    .line 22
    .line 23
    const-string v2, "maybeShowDownloadLanguageWithMobileConsent()."

    .line 24
    .line 25
    invoke-interface {v1, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-static {p0}, Lgvm;->a(Landroid/content/Context;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    const-class v1, Landroid/net/ConnectivityManager;

    .line 35
    .line 36
    invoke-virtual {p0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    check-cast p0, Landroid/net/ConnectivityManager;

    .line 41
    .line 42
    invoke-virtual {p0}, Landroid/net/ConnectivityManager;->getActiveNetwork()Landroid/net/Network;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    const-string v2, "isActiveWiFiConnection"

    .line 47
    .line 48
    if-nez v1, :cond_0

    .line 49
    .line 50
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    check-cast p0, Llpe;

    .line 55
    .line 56
    const/16 v1, 0x27

    .line 57
    .line 58
    invoke-interface {p0, v3, v2, v1, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    check-cast p0, Llpe;

    .line 63
    .line 64
    const-string v1, "no active network connection."

    .line 65
    .line 66
    invoke-interface {p0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_0
    invoke-virtual {p0, v1}, Landroid/net/ConnectivityManager;->getNetworkCapabilities(Landroid/net/Network;)Landroid/net/NetworkCapabilities;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    if-nez p0, :cond_1

    .line 75
    .line 76
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    check-cast p0, Llpe;

    .line 81
    .line 82
    const/16 v1, 0x2c

    .line 83
    .line 84
    invoke-interface {p0, v3, v2, v1, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    check-cast p0, Llpe;

    .line 89
    .line 90
    const-string v1, "no active network capability."

    .line 91
    .line 92
    invoke-interface {p0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_1
    const/4 v1, 0x1

    .line 97
    invoke-virtual {p0, v1}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    .line 98
    .line 99
    .line 100
    move-result p0

    .line 101
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    check-cast v1, Llpe;

    .line 106
    .line 107
    const/16 v6, 0x30

    .line 108
    .line 109
    invoke-interface {v1, v3, v2, v6, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    check-cast v1, Llpe;

    .line 114
    .line 115
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    const-string v2, "wifi connection %b."

    .line 120
    .line 121
    invoke-interface {v1, v2, p0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    :goto_0
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    check-cast p0, Llpe;

    .line 129
    .line 130
    const/16 v0, 0x6b

    .line 131
    .line 132
    invoke-interface {p0, v3, v4, v0, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    check-cast p0, Llpe;

    .line 137
    .line 138
    const/4 v0, 0x0

    .line 139
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    const-string v1, "wifiOnly pref %b."

    .line 144
    .line 145
    invoke-interface {p0, v1, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    return-void

    .line 149
    :cond_2
    invoke-virtual {v0}, Llns;->c()Lloq;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    check-cast p0, Llpe;

    .line 154
    .line 155
    const/16 v0, 0x67

    .line 156
    .line 157
    invoke-interface {p0, v3, v4, v0, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    check-cast p0, Llpe;

    .line 162
    .line 163
    const-string v0, "no network connection"

    .line 164
    .line 165
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    return-void
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method
