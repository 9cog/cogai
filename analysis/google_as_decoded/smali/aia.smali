.class public final Laia;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:Lobx;

.field public final b:Lbdx;


# direct methods
.method public constructor <init>(Lbdx;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Laia;->b:Lbdx;

    .line 5
    .line 6
    sget-object p1, Loby;->b:Loby;

    .line 7
    .line 8
    new-instance v0, Lahz;

    .line 9
    .line 10
    invoke-direct {v0, p0}, Lahz;-><init>(Laia;)V

    .line 11
    .line 12
    .line 13
    invoke-static {p1, v0}, Lobr;->l(Loby;Lofi;)Lobx;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Laia;->a:Lobx;

    .line 18
    .line 19
    return-void
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
