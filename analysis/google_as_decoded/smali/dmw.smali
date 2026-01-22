.class public final synthetic Ldmw;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lclm;


# instance fields
.field public final synthetic a:Ldnn;

.field public final synthetic b:Ljava/util/Locale;

.field public final synthetic c:Ldnl;


# direct methods
.method public synthetic constructor <init>(Ldnn;Ljava/util/Locale;Ldnl;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ldmw;->a:Ldnn;

    .line 5
    .line 6
    iput-object p2, p0, Ldmw;->b:Ljava/util/Locale;

    .line 7
    .line 8
    iput-object p3, p0, Ldmw;->c:Ldnl;

    .line 9
    .line 10
    return-void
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


# virtual methods
.method public final a(I)V
    .locals 6

    .line 1
    iget-object v0, p0, Ldmw;->a:Ldnn;

    .line 2
    .line 3
    iget-object v1, p0, Ldmw;->b:Ljava/util/Locale;

    .line 4
    .line 5
    iget-object p0, p0, Ldmw;->c:Ldnl;

    .line 6
    .line 7
    add-int/lit8 p1, p1, -0x1

    .line 8
    .line 9
    const-string v2, "triggerLocaleDownload"

    .line 10
    .line 11
    const-string v3, "com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/MultilangCaptionsBoxLayoutHelper"

    .line 12
    .line 13
    const-string v4, "MultilangCaptionsBoxLayoutHelper.java"

    .line 14
    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    const/4 v5, 0x1

    .line 18
    if-eq p1, v5, :cond_0

    .line 19
    .line 20
    sget-object p1, Ldnn;->a:Llph;

    .line 21
    .line 22
    invoke-virtual {p1}, Llns;->c()Lloq;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Llpe;

    .line 27
    .line 28
    const/16 v5, 0x4c2

    .line 29
    .line 30
    invoke-interface {p1, v3, v2, v5, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Llpe;

    .line 35
    .line 36
    const-string v2, "triggerLocaleDownload(): ASR Download cancelled %s"

    .line 37
    .line 38
    invoke-interface {p1, v2, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    new-instance p1, Ldms;

    .line 42
    .line 43
    const/4 v1, 0x6

    .line 44
    invoke-direct {p1, v0, p0, v1}, Ldms;-><init>(Ldnn;Ljava/lang/Object;I)V

    .line 45
    .line 46
    .line 47
    invoke-static {p1}, Ldor;->a(Ljava/lang/Runnable;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_0
    sget-object p1, Ldnn;->a:Llph;

    .line 52
    .line 53
    invoke-virtual {p1}, Llns;->h()Lloq;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    check-cast p1, Llpe;

    .line 58
    .line 59
    const/16 v5, 0x4bd

    .line 60
    .line 61
    invoke-interface {p1, v3, v2, v5, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    check-cast p1, Llpe;

    .line 66
    .line 67
    const-string v2, "triggerLocaleDownload(): ASR DownloadFailed() %s"

    .line 68
    .line 69
    invoke-interface {p1, v2, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    new-instance p1, Ldms;

    .line 73
    .line 74
    const/4 v1, 0x5

    .line 75
    invoke-direct {p1, v0, p0, v1}, Ldms;-><init>(Ldnn;Ljava/lang/Object;I)V

    .line 76
    .line 77
    .line 78
    invoke-static {p1}, Ldor;->a(Ljava/lang/Runnable;)V

    .line 79
    .line 80
    .line 81
    return-void

    .line 82
    :cond_1
    sget-object p1, Ldnn;->a:Llph;

    .line 83
    .line 84
    invoke-virtual {p1}, Llns;->c()Lloq;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    check-cast p1, Llpe;

    .line 89
    .line 90
    const/16 v5, 0x4b9

    .line 91
    .line 92
    invoke-interface {p1, v3, v2, v5, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    check-cast p1, Llpe;

    .line 97
    .line 98
    const-string v2, "triggerLocaleDownload(): ASR Download successful."

    .line 99
    .line 100
    invoke-interface {p1, v2}, Llpe;->s(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    new-instance p1, Ldmy;

    .line 104
    .line 105
    const/4 v2, 0x0

    .line 106
    invoke-direct {p1, v0, v1, p0, v2}, Ldmy;-><init>(Ldnn;Ljava/lang/Object;Ldnl;I)V

    .line 107
    .line 108
    .line 109
    invoke-static {p1}, Ldor;->a(Ljava/lang/Runnable;)V

    .line 110
    .line 111
    .line 112
    return-void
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
