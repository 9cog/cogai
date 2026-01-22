.class public final synthetic Lkcg;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;

.field private final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lkcj;Lkbg;I)V
    .locals 0

    .line 1
    iput p3, p0, Lkcg;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lkcg;->a:Ljava/lang/Object;

    iput-object p2, p0, Lkcg;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lkcj;Lmvj;I)V
    .locals 0

    .line 2
    iput p3, p0, Lkcg;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lkcg;->b:Ljava/lang/Object;

    iput-object p2, p0, Lkcg;->a:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, Lkcg;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lkcg;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lkcj;

    .line 8
    .line 9
    iget-object v1, v0, Lkcj;->f:Leqc;

    .line 10
    .line 11
    iget-object p0, p0, Lkcg;->a:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p0, Lmvj;

    .line 14
    .line 15
    invoke-virtual {v0, p0}, Lkcj;->b(Lmvj;)Lkbs;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {v1, p0}, Leqc;->b(Lkbs;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    iget-object v0, p0, Lkcg;->a:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v0, Lkcj;

    .line 26
    .line 27
    iget-object v1, v0, Lkcj;->b:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v0, v0, Lkcj;->f:Leqc;

    .line 30
    .line 31
    iget-object p0, p0, Lkcg;->b:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast p0, Lkbg;

    .line 34
    .line 35
    invoke-virtual {v0, v1, p0}, Leqc;->a(Ljava/lang/String;Lkbg;)V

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
