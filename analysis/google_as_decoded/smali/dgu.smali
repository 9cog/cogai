.class final Ldgu;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Ljava/util/Locale;


# direct methods
.method public constructor <init>(Ljava/util/Locale;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ldgu;->a:Ljava/util/Locale;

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
    .locals 4

    .line 1
    sget-object v0, Ldgw;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Llpe;

    .line 14
    .line 15
    const-string v0, "onFailure"

    .line 16
    .line 17
    const/16 v1, 0x8a

    .line 18
    .line 19
    const-string v2, "com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsLangFetcherImpl$1"

    .line 20
    .line 21
    const-string v3, "TtsLangFetcherImpl.java"

    .line 22
    .line 23
    invoke-interface {p1, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Llpe;

    .line 28
    .line 29
    const-string v0, "TtsLangFetcherImpl::onFailure(). Fetching %s locale lang pack is failed."

    .line 30
    .line 31
    iget-object p0, p0, Ldgu;->a:Ljava/util/Locale;

    .line 32
    .line 33
    invoke-interface {p1, v0, p0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    return-void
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

.method public final synthetic b(Ljava/lang/Object;)V
    .locals 7

    .line 1
    check-cast p1, Ldgi;

    .line 2
    .line 3
    sget-object v0, Ldgw;->a:Llph;

    .line 4
    .line 5
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Llpe;

    .line 10
    .line 11
    const-string v1, "onSuccess"

    .line 12
    .line 13
    const/16 v2, 0x7d

    .line 14
    .line 15
    const-string v3, "com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsLangFetcherImpl$1"

    .line 16
    .line 17
    const-string v4, "TtsLangFetcherImpl.java"

    .line 18
    .line 19
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Llpe;

    .line 24
    .line 25
    const-string v1, "TtsLangFetcherImpl::onSuccess(). Fetching %s locale lang pack was successful."

    .line 26
    .line 27
    iget-object p0, p0, Ldgu;->a:Ljava/util/Locale;

    .line 28
    .line 29
    invoke-interface {v0, v1, p0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    :try_start_0
    new-instance p0, Ljava/io/File;

    .line 33
    .line 34
    iget-object p1, p1, Ldgi;->a:Ldgh;

    .line 35
    .line 36
    iget-object p1, p1, Ldgh;->f:Ljava/lang/String;

    .line 37
    .line 38
    invoke-direct {p0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Ljava/io/File;->delete()Z
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :catch_0
    move-exception p0

    .line 46
    move-object v6, p0

    .line 47
    sget-object p0, Ldgw;->a:Llph;

    .line 48
    .line 49
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    const-string v3, "onSuccess"

    .line 54
    .line 55
    const/16 v4, 0x83

    .line 56
    .line 57
    const-string v1, "TtsLangFetcherImpl::onSuccess(). Error deleting temp file"

    .line 58
    .line 59
    const-string v2, "com/google/android/apps/miphone/aiai/captions/tulip/tts/androidimpl/TtsLangFetcherImpl$1"

    .line 60
    .line 61
    const-string v5, "TtsLangFetcherImpl.java"

    .line 62
    .line 63
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 64
    .line 65
    .line 66
    return-void
    .line 67
    .line 68
    .line 69
.end method
