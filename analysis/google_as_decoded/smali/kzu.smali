.class public final Lkzu;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkzx;


# instance fields
.field final synthetic a:Ljava/lang/Object;

.field private final synthetic b:I


# direct methods
.method public constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lkzu;->b:I

    .line 2
    .line 3
    iput-object p1, p0, Lkzu;->a:Ljava/lang/Object;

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
.method public final synthetic a(Lmjx;Ljava/lang/CharSequence;)Ljava/util/Iterator;
    .locals 2

    .line 1
    iget v0, p0, Lkzu;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    iget-object p0, p0, Lkzu;->a:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, Lkyu;

    .line 11
    .line 12
    invoke-virtual {p0, p2}, Lkyu;->a(Ljava/lang/CharSequence;)Lbdy;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    new-instance v0, Lkzv;

    .line 17
    .line 18
    invoke-direct {v0, p1, p2, p0}, Lkzv;-><init>(Lmjx;Ljava/lang/CharSequence;Lbdy;)V

    .line 19
    .line 20
    .line 21
    return-object v0

    .line 22
    :cond_0
    iget-object p0, p0, Lkzu;->a:Ljava/lang/Object;

    .line 23
    .line 24
    new-instance v0, Lkzs;

    .line 25
    .line 26
    check-cast p0, Lkyt;

    .line 27
    .line 28
    invoke-direct {v0, p1, p2, p0}, Lkzs;-><init>(Lmjx;Ljava/lang/CharSequence;Lkyt;)V

    .line 29
    .line 30
    .line 31
    return-object v0

    .line 32
    :cond_1
    iget-object p0, p0, Lkzu;->a:Ljava/lang/Object;

    .line 33
    .line 34
    new-instance v0, Lkzt;

    .line 35
    .line 36
    check-cast p0, Ljava/lang/String;

    .line 37
    .line 38
    invoke-direct {v0, p1, p2, p0}, Lkzt;-><init>(Lmjx;Ljava/lang/CharSequence;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    return-object v0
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
