.class final Lbto;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/content/ServiceConnection;


# instance fields
.field final synthetic a:Lbtr;


# direct methods
.method public constructor <init>(Lbtr;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lbto;->a:Lbtr;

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
.method public final onBindingDied(Landroid/content/ComponentName;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lbto;->a:Lbtr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lbtr;->d()V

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

.method public final onNullBinding(Landroid/content/ComponentName;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lbto;->a:Lbtr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lbtr;->d()V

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

.method public final onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lbto;->a:Lbtr;

    .line 2
    .line 3
    iget-object p1, p0, Lbtr;->c:Lbtq;

    .line 4
    .line 5
    invoke-interface {p1, p2}, Lbtq;->a(Landroid/os/IBinder;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, Lhgz;->at(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    const/4 p2, 0x3

    .line 13
    iput p2, p0, Lbtr;->f:I

    .line 14
    .line 15
    iput-object p1, p0, Lbtr;->d:Ljava/lang/Object;

    .line 16
    .line 17
    invoke-virtual {p0}, Lbtr;->a()Lmap;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, Lbtr;->e:Lmap;

    .line 22
    .line 23
    iget-object p1, p0, Lbtr;->d:Ljava/lang/Object;

    .line 24
    .line 25
    invoke-virtual {p0, p1}, Lbtr;->c(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    return-void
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

.method public final onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lbto;->a:Lbtr;

    .line 2
    .line 3
    iget-object p1, p0, Lbtr;->d:Ljava/lang/Object;

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0}, Lbtr;->d()V

    .line 9
    .line 10
    .line 11
    return-void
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
