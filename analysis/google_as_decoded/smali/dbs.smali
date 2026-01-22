.class public final synthetic Ldbs;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/function/Consumer;


# instance fields
.field public final synthetic a:Ldbu;

.field public final synthetic b:Llgy;


# direct methods
.method public synthetic constructor <init>(Ldbu;Llgy;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ldbs;->a:Ldbu;

    .line 5
    .line 6
    iput-object p2, p0, Ldbs;->b:Llgy;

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
.method public final accept(Ljava/lang/Object;)V
    .locals 7

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    iget-object p1, p0, Ldbs;->a:Ldbu;

    .line 4
    .line 5
    iget-object p1, p1, Ldbu;->a:Ldbv;

    .line 6
    .line 7
    iget-object v0, p1, Ldbv;->e:Ldgk;

    .line 8
    .line 9
    iget-object p0, p0, Ldbs;->b:Llgy;

    .line 10
    .line 11
    invoke-static {p0}, Lclu;->a(Llgy;)Llhz;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/16 v2, 0x8

    .line 16
    .line 17
    iget v3, p1, Ldbv;->j:I

    .line 18
    .line 19
    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-interface {v0, v1, v2}, Ldgk;->a(Ljava/util/Collection;I)Llgy;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sget-object v2, Ldbv;->a:Llph;

    .line 28
    .line 29
    invoke-virtual {v2}, Llns;->e()Lloq;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Llpe;

    .line 34
    .line 35
    const-string v3, "handleLanguagesUpdate"

    .line 36
    .line 37
    const/16 v4, 0xa6

    .line 38
    .line 39
    const-string v5, "com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesViewModel"

    .line 40
    .line 41
    const-string v6, "TtsVoicesViewModel.java"

    .line 42
    .line 43
    invoke-interface {v2, v5, v3, v4, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    check-cast v2, Llpe;

    .line 48
    .line 49
    invoke-virtual {v1}, Llhz;->size()I

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    const-string v4, "TypingVoicesViewModel::handleLanguagesUpdate(): Filtered size: %d. States: %s"

    .line 54
    .line 55
    invoke-interface {v2, v4, v3, p0}, Llpe;->z(Ljava/lang/String;ILjava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    iget-object p0, p1, Ldbv;->c:Labl;

    .line 59
    .line 60
    invoke-virtual {p0, v1}, Labl;->i(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    iget-object p0, p1, Ldbv;->d:Labl;

    .line 64
    .line 65
    invoke-virtual {p0, v0}, Labl;->i(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    return-void
    .line 69
.end method

.method public final synthetic andThen(Ljava/util/function/Consumer;)Ljava/util/function/Consumer;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
