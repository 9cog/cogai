.class public final Ljsi;
.super Ljsk;
.source "PG"


# direct methods
.method public constructor <init>(I)V
    .locals 2

    .line 1
    invoke-static {}, Ljsd;->a()Ljsc;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/16 v1, 0xb

    .line 6
    .line 7
    iput v1, v0, Ljsc;->a:I

    .line 8
    .line 9
    add-int/lit8 p1, p1, -0x1

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljsc;->b(I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljsc;->a()Ljsd;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-direct {p0, p1}, Ljsk;-><init>(Ljsd;)V

    .line 19
    .line 20
    .line 21
    return-void
    .line 22
    .line 23
    .line 24
    .line 25
.end method
