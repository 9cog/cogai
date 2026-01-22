.class final Lcdf;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lefv;


# instance fields
.field final synthetic a:Lcdi;


# direct methods
.method public constructor <init>(Lcdi;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcdf;->a:Lcdi;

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

.method private final c()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcdf;->a:Lcdi;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcdi;->i()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lcdf;->a:Lcdi;

    .line 10
    .line 11
    invoke-virtual {p0}, Lcdi;->f()V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object p0, p0, Lcdf;->a:Lcdi;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcdi;->h()V

    .line 18
    .line 19
    .line 20
    return-void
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
.end method


# virtual methods
.method public final a(Lefu;)V
    .locals 5

    .line 1
    sget-object v0, Lcdi;->a:Llph;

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
    const-string v1, "onLocaleChanged"

    .line 10
    .line 11
    const/16 v2, 0xcc

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/captions/activation/impl/ActivationManagerImpl$2"

    .line 14
    .line 15
    const-string v4, "ActivationManagerImpl.java"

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
    const-string v1, "onLocaleChanged(), newLocale: %s"

    .line 24
    .line 25
    invoke-interface {v0, v1, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-direct {p0}, Lcdf;->c()V

    .line 29
    .line 30
    .line 31
    return-void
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
.end method

.method public final b()V
    .locals 5

    .line 1
    sget-object v0, Lcdi;->a:Llph;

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
    const-string v1, "onSecondaryLocalesChanged"

    .line 10
    .line 11
    const/16 v2, 0xd2

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/captions/activation/impl/ActivationManagerImpl$2"

    .line 14
    .line 15
    const-string v4, "ActivationManagerImpl.java"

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
    const-string v1, "onSecondaryLocalesChanged()"

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-direct {p0}, Lcdf;->c()V

    .line 29
    .line 30
    .line 31
    return-void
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
.end method
