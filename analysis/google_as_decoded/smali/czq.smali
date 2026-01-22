.class public final synthetic Lczq;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lbjc;


# instance fields
.field public final synthetic a:Lczy;


# direct methods
.method public synthetic constructor <init>(Lczy;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lczq;->a:Lczy;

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
.method public final aR(Z)V
    .locals 3

    .line 1
    iget-object p0, p0, Lczq;->a:Lczy;

    .line 2
    .line 3
    iget-object v0, p0, Lczy;->e:Lcot;

    .line 4
    .line 5
    invoke-interface {v0}, Lcot;->e()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-ne v1, p1, :cond_0

    .line 11
    .line 12
    move-object v0, v2

    .line 13
    :cond_0
    const/4 v1, 0x1

    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    iget-object v2, p0, Lczy;->c:Lcnt;

    .line 19
    .line 20
    invoke-interface {v2, v1}, Lcnt;->b(I)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    iget-object v2, p0, Lczy;->c:Lcnt;

    .line 25
    .line 26
    invoke-interface {v2, v1}, Lcnt;->h(I)V

    .line 27
    .line 28
    .line 29
    :goto_0
    const-string v2, "Toggle preference changed"

    .line 30
    .line 31
    invoke-interface {v0, p1, v2}, Lcot;->g(ZLjava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    :cond_2
    if-eqz v2, :cond_4

    .line 39
    .line 40
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 41
    .line 42
    .line 43
    iget-object p0, p0, Lczy;->l:Ldaf;

    .line 44
    .line 45
    if-eqz p0, :cond_3

    .line 46
    .line 47
    invoke-interface {p0, p1}, Ldaf;->r(Z)V

    .line 48
    .line 49
    .line 50
    :cond_3
    move p0, v1

    .line 51
    goto :goto_1

    .line 52
    :cond_4
    const/4 p0, 0x0

    .line 53
    :goto_1
    sget-object p1, Lczy;->a:Llph;

    .line 54
    .line 55
    invoke-virtual {p1}, Llpf;->l()Lloq;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    if-eq v1, p0, :cond_5

    .line 60
    .line 61
    const-string p0, "Fail to toggle the switch."

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_5
    const-string p0, "Successfully toggle the switch."

    .line 65
    .line 66
    :goto_2
    invoke-interface {p1, p0}, Llpe;->s(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    return-void
.end method
