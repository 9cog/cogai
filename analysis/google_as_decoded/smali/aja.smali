.class public final Laja;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/Comparator;


# instance fields
.field private final synthetic a:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Laja;->a:I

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
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    iget p0, p0, Laja;->a:I

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    check-cast p1, Laiw;

    .line 6
    .line 7
    iget-object p0, p1, Laiw;->a:Ljava/lang/String;

    .line 8
    .line 9
    check-cast p2, Laiw;

    .line 10
    .line 11
    iget-object p1, p2, Laiw;->a:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {p0, p1}, Lobr;->n(Ljava/lang/Comparable;Ljava/lang/Comparable;)I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0

    .line 18
    :cond_0
    check-cast p1, Laiy;

    .line 19
    .line 20
    iget-object p0, p1, Laiy;->a:Ljava/lang/String;

    .line 21
    .line 22
    check-cast p2, Laiy;

    .line 23
    .line 24
    iget-object p1, p2, Laiy;->a:Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {p0, p1}, Lobr;->n(Ljava/lang/Comparable;Ljava/lang/Comparable;)I

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    return p0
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
