.class final Ljns;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ljns;->a:Ljava/lang/String;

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
    sget-object v0, Ljnt;->a:Llob;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Llpi;->a:Llot;

    .line 8
    .line 9
    const-string v2, "LanguagePackCBTrigger"

    .line 10
    .line 11
    invoke-interface {v0, v1, v2}, Lloq;->h(Llot;Ljava/lang/Object;)Lloq;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Llnz;

    .line 16
    .line 17
    invoke-interface {v0, p1}, Llnz;->i(Ljava/lang/Throwable;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Llnz;

    .line 22
    .line 23
    const-string v0, "onFailure"

    .line 24
    .line 25
    const/16 v1, 0x7c

    .line 26
    .line 27
    const-string v2, "com/google/android/libraries/speech/modeldownload/languagepacks/signals/DownloaderCallbacksTrigger$1"

    .line 28
    .line 29
    const-string v3, "DownloaderCallbacksTrigger.java"

    .line 30
    .line 31
    invoke-interface {p1, v2, v0, v1, v3}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Llnz;

    .line 36
    .line 37
    const-string v0, "%s callback failed."

    .line 38
    .line 39
    iget-object p0, p0, Ljns;->a:Ljava/lang/String;

    .line 40
    .line 41
    invoke-interface {p1, v0, p0}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    return-void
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

.method public final bridge synthetic b(Ljava/lang/Object;)V
    .locals 4

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    sget-object p1, Ljnt;->a:Llob;

    .line 4
    .line 5
    invoke-virtual {p1}, Llns;->b()Lloq;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    sget-object v0, Llpi;->a:Llot;

    .line 10
    .line 11
    const-string v1, "LanguagePackCBTrigger"

    .line 12
    .line 13
    invoke-interface {p1, v0, v1}, Lloq;->h(Llot;Ljava/lang/Object;)Lloq;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Llnz;

    .line 18
    .line 19
    const-string v0, "onSuccess"

    .line 20
    .line 21
    const/16 v1, 0x77

    .line 22
    .line 23
    const-string v2, "com/google/android/libraries/speech/modeldownload/languagepacks/signals/DownloaderCallbacksTrigger$1"

    .line 24
    .line 25
    const-string v3, "DownloaderCallbacksTrigger.java"

    .line 26
    .line 27
    invoke-interface {p1, v2, v0, v1, v3}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Llnz;

    .line 32
    .line 33
    const-string v0, "%s callback done."

    .line 34
    .line 35
    iget-object p0, p0, Ljns;->a:Ljava/lang/String;

    .line 36
    .line 37
    invoke-interface {p1, v0, p0}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    return-void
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
