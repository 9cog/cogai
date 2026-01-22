.class final Lcnj;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Lj$/util/Optional;


# direct methods
.method public constructor <init>(Lj$/util/Optional;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcnj;->a:Lj$/util/Optional;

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
    sget-object p0, Lcnq;->a:Llph;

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
    const/16 v4, 0x252

    .line 10
    .line 11
    const-string v1, "notifyLanguagePickerResult(): Remote error while invoking notifyLanguagePickerResult remote language manager."

    .line 12
    .line 13
    const-string v2, "com/google/android/apps/miphone/aiai/captions/language/remoteimpl/RemoteLanguageManagerImpl$5"

    .line 14
    .line 15
    const-string v5, "RemoteLanguageManagerImpl.java"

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

.method public final synthetic b(Ljava/lang/Object;)V
    .locals 7

    .line 1
    check-cast p1, Lcky;

    .line 2
    .line 3
    :try_start_0
    iget-object p1, p1, Lcky;->b:Lckn;

    .line 4
    .line 5
    iget-object p0, p0, Lcnj;->a:Lj$/util/Optional;

    .line 6
    .line 7
    const-string v0, ""

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Ljava/lang/String;

    .line 14
    .line 15
    invoke-interface {p1, p0}, Lckn;->i(Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :catch_0
    move-exception p0

    .line 20
    move-object v6, p0

    .line 21
    sget-object p0, Lcnq;->a:Llph;

    .line 22
    .line 23
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-string v3, "onSuccess"

    .line 28
    .line 29
    const/16 v4, 0x24a

    .line 30
    .line 31
    const-string v1, "notifyLanguagePickerResult(): Remote error while invoking notifyLanguagePickerResult remote language manager."

    .line 32
    .line 33
    const-string v2, "com/google/android/apps/miphone/aiai/captions/language/remoteimpl/RemoteLanguageManagerImpl$5"

    .line 34
    .line 35
    const-string v5, "RemoteLanguageManagerImpl.java"

    .line 36
    .line 37
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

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
