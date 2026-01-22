.class public final synthetic Ljnq;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljkw;

.field public final synthetic b:Ljava/lang/Object;

.field private final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Ljkw;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p3, p0, Ljnq;->c:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ljnq;->a:Ljkw;

    .line 7
    .line 8
    iput-object p2, p0, Ljnq;->b:Ljava/lang/Object;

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
.method public final run()V
    .locals 5

    .line 1
    iget v0, p0, Ljnq;->c:I

    .line 2
    .line 3
    const-string v1, "com/google/android/libraries/speech/modeldownload/languagepacks/signals/DownloaderCallbacksTrigger"

    .line 4
    .line 5
    const-string v2, "DownloaderCallbacksTrigger.java"

    .line 6
    .line 7
    const-string v3, "LanguagePackCBTrigger"

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    const/4 v4, 0x1

    .line 12
    if-eq v0, v4, :cond_0

    .line 13
    .line 14
    sget-object v0, Ljnt;->a:Llob;

    .line 15
    .line 16
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v4, Llpi;->a:Llot;

    .line 21
    .line 22
    invoke-interface {v0, v4, v3}, Lloq;->h(Llot;Ljava/lang/Object;)Lloq;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Llnz;

    .line 27
    .line 28
    const-string v3, "onInstallRequest"

    .line 29
    .line 30
    const/16 v4, 0x68

    .line 31
    .line 32
    invoke-interface {v0, v1, v3, v4, v2}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Llnz;

    .line 37
    .line 38
    iget-object v1, p0, Ljnq;->a:Ljkw;

    .line 39
    .line 40
    iget-object p0, p0, Ljnq;->b:Ljava/lang/Object;

    .line 41
    .line 42
    invoke-virtual {v1}, Ljkw;->b()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    const-string v3, "Triggering callback on request of [%s]: %s"

    .line 55
    .line 56
    invoke-interface {v0, v3, v1, v2}, Llnz;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    invoke-interface {p0}, Ljnv;->a()V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_0
    sget-object v0, Ljnt;->a:Llob;

    .line 64
    .line 65
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    sget-object v4, Llpi;->a:Llot;

    .line 70
    .line 71
    invoke-interface {v0, v4, v3}, Lloq;->h(Llot;Ljava/lang/Object;)Lloq;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Llnz;

    .line 76
    .line 77
    const-string v3, "onInstallComplete"

    .line 78
    .line 79
    const/16 v4, 0x36

    .line 80
    .line 81
    invoke-interface {v0, v1, v3, v4, v2}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    check-cast v0, Llnz;

    .line 86
    .line 87
    iget-object v1, p0, Ljnq;->a:Ljkw;

    .line 88
    .line 89
    iget-object p0, p0, Ljnq;->b:Ljava/lang/Object;

    .line 90
    .line 91
    invoke-virtual {v1}, Ljkw;->b()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    const-string v3, "Triggering callback on installation of [%s]: %s"

    .line 104
    .line 105
    invoke-interface {v0, v3, v1, v2}, Llnz;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    invoke-interface {p0}, Ljnu;->a()V

    .line 109
    .line 110
    .line 111
    return-void

    .line 112
    :cond_1
    sget-object v0, Ljnt;->a:Llob;

    .line 113
    .line 114
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    sget-object v4, Llpi;->a:Llot;

    .line 119
    .line 120
    invoke-interface {v0, v4, v3}, Lloq;->h(Llot;Ljava/lang/Object;)Lloq;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    check-cast v0, Llnz;

    .line 125
    .line 126
    const-string v3, "onUninstallComplete"

    .line 127
    .line 128
    const/16 v4, 0x4f

    .line 129
    .line 130
    invoke-interface {v0, v1, v3, v4, v2}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    check-cast v0, Llnz;

    .line 135
    .line 136
    iget-object v1, p0, Ljnq;->a:Ljkw;

    .line 137
    .line 138
    iget-object p0, p0, Ljnq;->b:Ljava/lang/Object;

    .line 139
    .line 140
    invoke-virtual {v1}, Ljkw;->b()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    const-string v3, "Triggering callback on uninstall of [%s]: %s"

    .line 153
    .line 154
    invoke-interface {v0, v3, v1, v2}, Llnz;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    invoke-interface {p0}, Ljnw;->a()V

    .line 158
    .line 159
    .line 160
    return-void
    .line 161
    .line 162
    .line 163
    .line 164
.end method
