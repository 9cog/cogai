.class public final Ljwf;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljwh;


# instance fields
.field private final synthetic a:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Ljwf;->a:I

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
.method public final a(Ljwz;)V
    .locals 0

    .line 1
    iget p0, p0, Ljwf;->a:I

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    instance-of p0, p1, Ljwx;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    check-cast p1, Ljwx;

    .line 10
    .line 11
    invoke-interface {p1}, Ljwx;->a()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void

    .line 15
    :cond_1
    instance-of p0, p1, Ljwv;

    .line 16
    .line 17
    if-eqz p0, :cond_2

    .line 18
    .line 19
    check-cast p1, Ljwv;

    .line 20
    .line 21
    invoke-interface {p1}, Ljwv;->a()V

    .line 22
    .line 23
    .line 24
    :cond_2
    return-void
    .line 25
.end method
