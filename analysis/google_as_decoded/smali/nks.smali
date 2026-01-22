.class public final Lnks;
.super Lnhd;
.source "PG"


# instance fields
.field public final a:Lnxd;

.field public final b:Lnlg;

.field private c:Z


# direct methods
.method public constructor <init>(Lnko;Lnkt;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lnhd;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lnlg;

    .line 5
    .line 6
    invoke-direct {v0}, Lnlg;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lnks;->b:Lnlg;

    .line 10
    .line 11
    iput-object p1, v0, Lnlg;->b:Ljava/lang/Object;

    .line 12
    .line 13
    new-instance p1, Lnxd;

    .line 14
    .line 15
    new-instance v0, Lnkr;

    .line 16
    .line 17
    invoke-direct {v0, p0, p2}, Lnkr;-><init>(Lnks;Lnkt;)V

    .line 18
    .line 19
    .line 20
    invoke-direct {p1, v0}, Lnxd;-><init>(Lnxb;)V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Lnks;->a:Lnxd;

    .line 24
    .line 25
    const/4 p0, 0x0

    .line 26
    iput-boolean p0, p1, Lnxd;->m:Z

    .line 27
    .line 28
    iput-boolean p0, p1, Lnxd;->p:Z

    .line 29
    .line 30
    return-void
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
.method public final a()Lnju;
    .locals 3

    .line 1
    iget-boolean v0, p0, Lnks;->c:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    xor-int/2addr v0, v1

    .line 5
    const-string v2, "BinderServerBuilder can only be used to build one server instance."

    .line 6
    .line 7
    invoke-static {v0, v2}, Lhgz;->an(ZLjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iput-boolean v1, p0, Lnks;->c:Z

    .line 11
    .line 12
    new-instance v0, Lnxl;

    .line 13
    .line 14
    invoke-direct {v0}, Lnxl;-><init>()V

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, Lnks;->a:Lnxd;

    .line 18
    .line 19
    iget-object v1, v1, Lnxd;->e:Ljava/util/List;

    .line 20
    .line 21
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lnks;->a:Lnxd;

    .line 25
    .line 26
    iget-object v1, p0, Lnks;->b:Lnlg;

    .line 27
    .line 28
    iget-object v0, v0, Lnxd;->i:Lnud;

    .line 29
    .line 30
    iput-object v0, v1, Lnlg;->c:Ljava/lang/Object;

    .line 31
    .line 32
    invoke-super {p0}, Lnhd;->a()Lnju;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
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

.method public final d()Logl;
    .locals 0

    .line 1
    iget-object p0, p0, Lnks;->a:Lnxd;

    .line 2
    .line 3
    return-object p0
    .line 4
    .line 5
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
.end method
