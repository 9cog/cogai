.class public final synthetic Lnwb;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lnwc;I)V
    .locals 0

    .line 1
    iput p2, p0, Lnwb;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lnwb;->a:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lnwd;I)V
    .locals 0

    .line 2
    iput p2, p0, Lnwb;->b:I

    iput-object p1, p0, Lnwb;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, Lnwb;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lnwb;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lnjj;

    .line 8
    .line 9
    invoke-virtual {p0}, Lnjj;->d()V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object p0, p0, Lnwb;->a:Ljava/lang/Object;

    .line 14
    .line 15
    new-instance v0, Lnwb;

    .line 16
    .line 17
    check-cast p0, Lnwc;

    .line 18
    .line 19
    iget-object p0, p0, Lnwc;->a:Lnwd;

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    invoke-direct {v0, p0, v1}, Lnwb;-><init>(Lnwd;I)V

    .line 23
    .line 24
    .line 25
    iget-object p0, p0, Lnwd;->c:Lnwa;

    .line 26
    .line 27
    invoke-interface {p0, v0}, Lnwa;->b(Ljava/lang/Runnable;)V

    .line 28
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
