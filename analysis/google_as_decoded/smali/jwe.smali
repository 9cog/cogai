.class public final Ljwe;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljwh;


# instance fields
.field final synthetic a:Ljava/lang/Object;

.field private final synthetic b:I


# direct methods
.method public constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Ljwe;->b:I

    .line 2
    .line 3
    iput-object p1, p0, Ljwe;->a:Ljava/lang/Object;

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
.method public final a(Ljwz;)V
    .locals 2

    .line 1
    iget v0, p0, Ljwe;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_5

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_3

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq v0, v1, :cond_1

    .line 10
    .line 11
    instance-of v0, p1, Ljwc;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Ljwe;->a:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast p0, Landroid/os/Bundle;

    .line 18
    .line 19
    invoke-static {p1, p0}, Ljwi;->e(Ljwz;Landroid/os/Bundle;)V

    .line 20
    .line 21
    .line 22
    check-cast p1, Ljwc;

    .line 23
    .line 24
    invoke-interface {p1}, Ljwc;->a()V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void

    .line 28
    :cond_1
    instance-of v0, p1, Ljwa;

    .line 29
    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    iget-object p0, p0, Ljwe;->a:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast p0, Landroid/os/Bundle;

    .line 35
    .line 36
    invoke-static {p1, p0}, Ljwi;->e(Ljwz;Landroid/os/Bundle;)V

    .line 37
    .line 38
    .line 39
    check-cast p1, Ljwa;

    .line 40
    .line 41
    invoke-interface {p1}, Ljwa;->a()V

    .line 42
    .line 43
    .line 44
    :cond_2
    return-void

    .line 45
    :cond_3
    instance-of v0, p1, Ljvw;

    .line 46
    .line 47
    if-eqz v0, :cond_4

    .line 48
    .line 49
    iget-object p0, p0, Ljwe;->a:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p0, Landroid/os/Bundle;

    .line 52
    .line 53
    invoke-static {p1, p0}, Ljwi;->e(Ljwz;Landroid/os/Bundle;)V

    .line 54
    .line 55
    .line 56
    check-cast p1, Ljvw;

    .line 57
    .line 58
    invoke-interface {p1}, Ljvw;->a()V

    .line 59
    .line 60
    .line 61
    :cond_4
    return-void

    .line 62
    :cond_5
    iget-object p0, p0, Ljwe;->a:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast p0, Ljwi;

    .line 65
    .line 66
    invoke-virtual {p0, p1}, Ljwi;->d(Ljwz;)V

    .line 67
    .line 68
    .line 69
    return-void
.end method
