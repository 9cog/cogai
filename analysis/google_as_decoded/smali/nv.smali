.class final Lnv;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmy;


# instance fields
.field final synthetic a:Lnx;

.field private final b:Lnq;


# direct methods
.method public constructor <init>(Lnx;Lnq;)V
    .locals 1

    .line 1
    const-string v0, "onBackPressedCallback"

    .line 2
    .line 3
    invoke-static {p2, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lnv;->a:Lnx;

    .line 7
    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, Lnv;->b:Lnq;

    .line 12
    .line 13
    return-void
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
.method public final b()V
    .locals 2

    .line 1
    iget-object v0, p0, Lnv;->a:Lnx;

    .line 2
    .line 3
    iget-object v0, v0, Lnx;->a:Locz;

    .line 4
    .line 5
    iget-object v1, p0, Lnv;->b:Lnq;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Locz;->remove(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lnv;->a:Lnx;

    .line 11
    .line 12
    iget-object v0, v0, Lnx;->b:Lnq;

    .line 13
    .line 14
    iget-object v1, p0, Lnv;->b:Lnq;

    .line 15
    .line 16
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    iget-object v0, p0, Lnv;->b:Lnq;

    .line 24
    .line 25
    invoke-virtual {v0}, Lnq;->a()V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lnv;->a:Lnx;

    .line 29
    .line 30
    iput-object v1, v0, Lnx;->b:Lnq;

    .line 31
    .line 32
    :cond_0
    iget-object v0, p0, Lnv;->b:Lnq;

    .line 33
    .line 34
    invoke-virtual {v0, p0}, Lnq;->f(Lmy;)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lnv;->b:Lnq;

    .line 38
    .line 39
    iget-object v0, v0, Lnq;->d:Lofi;

    .line 40
    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    invoke-interface {v0}, Lofi;->a()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    :cond_1
    iget-object p0, p0, Lnv;->b:Lnq;

    .line 47
    .line 48
    iput-object v1, p0, Lnq;->d:Lofi;

    .line 49
    .line 50
    return-void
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
