.class final Lblf;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# instance fields
.field final synthetic a:Ljava/lang/Object;

.field final synthetic b:Ljava/lang/Object;

.field private final synthetic c:I


# direct methods
.method public constructor <init>(Lblg;Lbla;I)V
    .locals 0

    .line 1
    iput p3, p0, Lblf;->c:I

    iput-object p1, p0, Lblf;->a:Ljava/lang/Object;

    iput-object p2, p0, Lblf;->b:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Logp;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .locals 0

    .line 2
    iput p2, p0, Lblf;->c:I

    const-string p2, "DELETE FROM action_invocations WHERE app_key == ?"

    iput-object p2, p0, Lblf;->b:Ljava/lang/Object;

    iput-object p1, p0, Lblf;->a:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Logp;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lblf;->c:I

    .line 2
    .line 3
    const-string v1, "_connection"

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p1, Lbdx;

    .line 8
    .line 9
    invoke-static {p1, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lblf;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Lbdx;->l(Ljava/lang/String;)Laih;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    :try_start_0
    iget-object p0, p0, Lblf;->a:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p0, Ljava/lang/String;

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    invoke-interface {p1, v0, p0}, Lajk;->i(ILjava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-interface {p1}, Lajk;->m()Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    .line 30
    .line 31
    invoke-interface {p1}, Lajk;->j()V

    .line 32
    .line 33
    .line 34
    sget-object p0, Locn;->a:Locn;

    .line 35
    .line 36
    return-object p0

    .line 37
    :catchall_0
    move-exception p0

    .line 38
    invoke-interface {p1}, Lajk;->j()V

    .line 39
    .line 40
    .line 41
    throw p0

    .line 42
    :cond_0
    check-cast p1, Lbdx;

    .line 43
    .line 44
    invoke-static {p1, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lblf;->b:Ljava/lang/Object;

    .line 48
    .line 49
    iget-object p0, p0, Lblf;->a:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p0, Lblg;

    .line 52
    .line 53
    iget-object p0, p0, Lblg;->a:Lafr;

    .line 54
    .line 55
    invoke-virtual {p0, p1, v0}, Lafr;->d(Lbdx;Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    sget-object p0, Locn;->a:Locn;

    .line 59
    .line 60
    return-object p0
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
