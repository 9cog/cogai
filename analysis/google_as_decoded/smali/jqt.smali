.class public final Ljqt;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Lj$/util/Optional;

.field final synthetic b:Ljqy;


# direct methods
.method public constructor <init>(Ljqy;Lj$/util/Optional;)V
    .locals 0

    .line 1
    iput-object p2, p0, Ljqt;->a:Lj$/util/Optional;

    .line 2
    .line 3
    iput-object p1, p0, Ljqt;->b:Ljqy;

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
    sget-object p1, Ljqy;->a:Llob;

    .line 2
    .line 3
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    sget-object v0, Llpi;->a:Llot;

    .line 8
    .line 9
    const-string v1, "ModelManagerImpl"

    .line 10
    .line 11
    invoke-interface {p1, v0, v1}, Lloq;->h(Llot;Ljava/lang/Object;)Lloq;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Llnz;

    .line 16
    .line 17
    const-string v0, "onFailure"

    .line 18
    .line 19
    const/16 v1, 0xdf

    .line 20
    .line 21
    const-string v2, "com/google/android/libraries/speech/modelmanager/languagepack/ModelManagerImpl$1"

    .line 22
    .line 23
    const-string v3, "ModelManagerImpl.java"

    .line 24
    .line 25
    invoke-interface {p1, v2, v0, v1, v3}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Llnz;

    .line 30
    .line 31
    const-string v0, "Error pack read."

    .line 32
    .line 33
    invoke-interface {p1, v0}, Llnz;->s(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    new-instance p1, Ljqp;

    .line 37
    .line 38
    const/4 v0, 0x4

    .line 39
    invoke-direct {p1, v0}, Ljqp;-><init>(I)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Ljqt;->b:Ljqy;

    .line 43
    .line 44
    iget-object v0, v0, Ljqy;->f:Lj$/util/Optional;

    .line 45
    .line 46
    invoke-virtual {v0, p1}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 47
    .line 48
    .line 49
    iget-object p0, p0, Ljqt;->a:Lj$/util/Optional;

    .line 50
    .line 51
    invoke-static {p0}, Ljqy;->c(Lj$/util/Optional;)V

    .line 52
    .line 53
    .line 54
    return-void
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
    .locals 3

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    sget-object p0, Ljqy;->a:Llob;

    .line 4
    .line 5
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object p1, Llpi;->a:Llot;

    .line 10
    .line 11
    const-string v0, "ModelManagerImpl"

    .line 12
    .line 13
    invoke-interface {p0, p1, v0}, Lloq;->h(Llot;Ljava/lang/Object;)Lloq;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Llnz;

    .line 18
    .line 19
    const-string p1, "onSuccess"

    .line 20
    .line 21
    const/16 v0, 0xda

    .line 22
    .line 23
    const-string v1, "com/google/android/libraries/speech/modelmanager/languagepack/ModelManagerImpl$1"

    .line 24
    .line 25
    const-string v2, "ModelManagerImpl.java"

    .line 26
    .line 27
    invoke-interface {p0, v1, p1, v0, v2}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Llnz;

    .line 32
    .line 33
    const-string p1, "Success pack read."

    .line 34
    .line 35
    invoke-interface {p0, p1}, Llnz;->s(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    return-void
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
