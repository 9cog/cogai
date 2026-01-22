.class final Lgij;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Lgil;


# direct methods
.method public constructor <init>(Lgil;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lgij;->a:Lgil;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 7

    .line 1
    sget-object p0, Lgil;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v3, "onFailure"

    .line 8
    .line 9
    const/16 v4, 0xeb

    .line 10
    .line 11
    const-string v1, "Failed to get input stream"

    .line 12
    .line 13
    const-string v2, "com/google/android/apps/miphone/aiai/speech/audio/AiAiAudioController$2"

    .line 14
    .line 15
    const-string v5, "AiAiAudioController.java"

    .line 16
    .line 17
    move-object v6, p1

    .line 18
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    return-void
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final bridge synthetic b(Ljava/lang/Object;)V
    .locals 7

    .line 1
    check-cast p1, Ljava/io/InputStream;

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :catch_0
    move-exception v6

    .line 8
    sget-object p1, Lgil;->a:Llph;

    .line 9
    .line 10
    invoke-virtual {p1}, Llns;->g()Lloq;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const-string v3, "onSuccess"

    .line 15
    .line 16
    const/16 v4, 0xe4

    .line 17
    .line 18
    const-string v1, "Failed to close input stream"

    .line 19
    .line 20
    const-string v2, "com/google/android/apps/miphone/aiai/speech/audio/AiAiAudioController$2"

    .line 21
    .line 22
    const-string v5, "AiAiAudioController.java"

    .line 23
    .line 24
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object p0, p0, Lgij;->a:Lgil;

    .line 28
    .line 29
    iget-object p0, p0, Lgil;->c:Ljtg;

    .line 30
    .line 31
    invoke-interface {p0}, Ljtg;->b()V

    .line 32
    .line 33
    .line 34
    return-void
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
.end method
