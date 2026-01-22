.class public final Loau;
.super Loat;
.source "PG"


# instance fields
.field private final a:Lobe;

.field private final b:Loar;


# direct methods
.method public constructor <init>(Lobe;Loar;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Loat;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Loau;->a:Lobe;

    .line 5
    .line 6
    iput-object p2, p0, Loau;->b:Loar;

    .line 7
    .line 8
    instance-of p0, p1, Loay;

    .line 9
    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    check-cast p1, Loay;

    .line 13
    .line 14
    invoke-interface {p1, p2}, Loay;->a(Loar;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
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
.method public final ad(Lnkf;Lniy;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lnkf;->h()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Loau;->a:Lobe;

    .line 8
    .line 9
    invoke-interface {p0}, Lobe;->b()V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object p0, p0, Loau;->a:Lobe;

    .line 14
    .line 15
    new-instance v0, Lnki;

    .line 16
    .line 17
    invoke-direct {v0, p1, p2}, Lnki;-><init>(Lnkf;Lniy;)V

    .line 18
    .line 19
    .line 20
    invoke-interface {p0, v0}, Lobe;->c(Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    return-void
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

.method public final ae(Lniy;)V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final af(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Loau;->a:Lobe;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lobe;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Loau;->b:Loar;

    .line 7
    .line 8
    iget-boolean p1, p0, Loar;->b:Z

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Loar;->e()V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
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

.method public final ag()V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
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

.method public final f()V
    .locals 1

    .line 1
    iget-object p0, p0, Loau;->b:Loar;

    .line 2
    .line 3
    iget v0, p0, Loar;->a:I

    .line 4
    .line 5
    if-lez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Loar;->e()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method
