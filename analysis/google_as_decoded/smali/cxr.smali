.class public final synthetic Lcxr;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcxv;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcxv;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcxr;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcxr;->a:Lcxv;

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
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, Lcxr;->b:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    iget-object p0, p0, Lcxr;->a:Lcxv;

    .line 8
    .line 9
    if-eq v0, v2, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcxv;->b()V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v0, p0, Lcxv;->e:Ldhw;

    .line 16
    .line 17
    invoke-interface {v0}, Ldhw;->h()V

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, Lcxv;->d:Ldca;

    .line 21
    .line 22
    invoke-interface {p0, v1}, Ldca;->b(Lchv;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    iget-object p0, p0, Lcxr;->a:Lcxv;

    .line 27
    .line 28
    iget-object v0, p0, Lcxv;->e:Ldhw;

    .line 29
    .line 30
    invoke-interface {v0}, Ldhw;->i()V

    .line 31
    .line 32
    .line 33
    iget-object p0, p0, Lcxv;->d:Ldca;

    .line 34
    .line 35
    invoke-interface {p0, v1}, Ldca;->b(Lchv;)V

    .line 36
    .line 37
    .line 38
    return-void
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
