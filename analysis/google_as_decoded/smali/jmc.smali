.class public final Ljmc;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Ljmd;


# direct methods
.method public constructor <init>(Ljmd;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ljmc;->a:Ljmd;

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
    sget-object v0, Ljjc;->I:Ljjq;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-virtual {v0, v1}, Ljjq;->a(I)Ljjs;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object p0, p0, Ljmc;->a:Ljmd;

    .line 9
    .line 10
    iget-object p0, p0, Ljmd;->d:Ljir;

    .line 11
    .line 12
    invoke-interface {p0, v0}, Ljir;->a(Ljjn;)V

    .line 13
    .line 14
    .line 15
    sget-object p0, Ljmd;->a:Llph;

    .line 16
    .line 17
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v3, "onFailure"

    .line 22
    .line 23
    const/16 v4, 0x50

    .line 24
    .line 25
    const-string v1, "Error when background downloading LanguagePacks"

    .line 26
    .line 27
    const-string v2, "com/google/android/libraries/speech/modeldownload/languagepacks/backgroundtask/LanguagePackMaintenance$1"

    .line 28
    .line 29
    const-string v5, "LanguagePackMaintenance.java"

    .line 30
    .line 31
    move-object v6, p1

    .line 32
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    return-void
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

.method public final bridge synthetic b(Ljava/lang/Object;)V
    .locals 4

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    sget-object p1, Ljmd;->a:Llph;

    .line 4
    .line 5
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Llpe;

    .line 10
    .line 11
    const-string v0, "onSuccess"

    .line 12
    .line 13
    const/16 v1, 0x49

    .line 14
    .line 15
    const-string v2, "com/google/android/libraries/speech/modeldownload/languagepacks/backgroundtask/LanguagePackMaintenance$1"

    .line 16
    .line 17
    const-string v3, "LanguagePackMaintenance.java"

    .line 18
    .line 19
    invoke-interface {p1, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Llpe;

    .line 24
    .line 25
    const-string v0, "Background LanguagePack updates finished successfully"

    .line 26
    .line 27
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    sget-object p1, Ljjc;->I:Ljjq;

    .line 31
    .line 32
    const/4 v0, 0x1

    .line 33
    invoke-virtual {p1, v0}, Ljjq;->a(I)Ljjs;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iget-object p0, p0, Ljmc;->a:Ljmd;

    .line 38
    .line 39
    iget-object p0, p0, Ljmd;->d:Ljir;

    .line 40
    .line 41
    invoke-interface {p0, p1}, Ljir;->a(Ljjn;)V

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
