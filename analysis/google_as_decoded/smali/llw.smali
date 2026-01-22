.class final Lllw;
.super Lldr;
.source "PG"


# instance fields
.field final a:Ljava/lang/Comparable;

.field final synthetic b:Llma;


# direct methods
.method public constructor <init>(Llma;Ljava/lang/Comparable;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lllw;->b:Llma;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lldr;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Llma;->S()Ljava/lang/Comparable;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lllw;->a:Ljava/lang/Comparable;

    .line 11
    .line 12
    return-void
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
.method protected final bridge synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Ljava/lang/Comparable;

    .line 2
    .line 3
    iget-object v0, p0, Lllw;->a:Ljava/lang/Comparable;

    .line 4
    .line 5
    invoke-static {p1, v0}, Llma;->T(Ljava/lang/Comparable;Ljava/lang/Comparable;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0

    .line 13
    :cond_0
    iget-object p0, p0, Lllw;->b:Llma;

    .line 14
    .line 15
    iget-object p0, p0, Llma;->a:Llfi;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Llfi;->a(Ljava/lang/Comparable;)Ljava/lang/Comparable;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
    .line 22
    .line 23
    .line 24
    .line 25
.end method
