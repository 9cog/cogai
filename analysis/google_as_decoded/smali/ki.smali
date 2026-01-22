.class public final Lki;
.super Lkr;
.source "PG"


# instance fields
.field final synthetic a:Ljjw;


# direct methods
.method public constructor <init>(Ljjw;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lki;->a:Ljjw;

    .line 2
    .line 3
    invoke-direct {p0}, Lkr;-><init>()V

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
.method public final F()V
    .locals 1

    .line 1
    iget-object p0, p0, Lki;->a:Ljjw;

    .line 2
    .line 3
    iget-object v0, p0, Ljjw;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lkp;

    .line 6
    .line 7
    invoke-virtual {v0}, Lkp;->b()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p0, Ljjw;->b:I

    .line 12
    .line 13
    iget-object p0, p0, Ljjw;->c:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p0, Lip;

    .line 16
    .line 17
    iget-object v0, p0, Lip;->a:Lin;

    .line 18
    .line 19
    invoke-virtual {v0}, Lkp;->o()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lip;->b()V

    .line 23
    .line 24
    .line 25
    return-void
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

.method public final G(II)V
    .locals 2

    .line 1
    iget-object v0, p0, Lki;->a:Ljjw;

    .line 2
    .line 3
    iget v1, v0, Ljjw;->b:I

    .line 4
    .line 5
    add-int/2addr v1, p2

    .line 6
    iput v1, v0, Ljjw;->b:I

    .line 7
    .line 8
    iget-object v1, v0, Ljjw;->c:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Lip;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Lip;->e(Ljjw;)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    add-int/2addr p1, v0

    .line 17
    iget-object v0, v1, Lip;->a:Lin;

    .line 18
    .line 19
    invoke-virtual {v0, p1, p2}, Lkp;->q(II)V

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, Lki;->a:Ljjw;

    .line 23
    .line 24
    iget p1, p0, Ljjw;->b:I

    .line 25
    .line 26
    if-lez p1, :cond_0

    .line 27
    .line 28
    iget-object p1, p0, Ljjw;->a:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast p1, Lkp;

    .line 31
    .line 32
    iget p1, p1, Lkp;->c:I

    .line 33
    .line 34
    const/4 p2, 0x2

    .line 35
    if-ne p1, p2, :cond_0

    .line 36
    .line 37
    iget-object p0, p0, Ljjw;->c:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast p0, Lip;

    .line 40
    .line 41
    invoke-virtual {p0}, Lip;->b()V

    .line 42
    .line 43
    .line 44
    :cond_0
    return-void
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method

.method public final H(II)V
    .locals 2

    .line 1
    iget-object v0, p0, Lki;->a:Ljjw;

    .line 2
    .line 3
    iget v1, v0, Ljjw;->b:I

    .line 4
    .line 5
    sub-int/2addr v1, p2

    .line 6
    iput v1, v0, Ljjw;->b:I

    .line 7
    .line 8
    iget-object v1, v0, Ljjw;->c:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Lip;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Lip;->e(Ljjw;)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    add-int/2addr p1, v0

    .line 17
    iget-object v0, v1, Lip;->a:Lin;

    .line 18
    .line 19
    invoke-virtual {v0, p1, p2}, Lkp;->r(II)V

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, Lki;->a:Ljjw;

    .line 23
    .line 24
    iget p1, p0, Ljjw;->b:I

    .line 25
    .line 26
    if-gtz p1, :cond_0

    .line 27
    .line 28
    iget-object p1, p0, Ljjw;->a:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast p1, Lkp;

    .line 31
    .line 32
    iget p1, p1, Lkp;->c:I

    .line 33
    .line 34
    const/4 p2, 0x2

    .line 35
    if-ne p1, p2, :cond_0

    .line 36
    .line 37
    iget-object p0, p0, Ljjw;->c:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast p0, Lip;

    .line 40
    .line 41
    invoke-virtual {p0}, Lip;->b()V

    .line 42
    .line 43
    .line 44
    :cond_0
    return-void
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method

.method public final I()V
    .locals 0

    .line 1
    iget-object p0, p0, Lki;->a:Ljjw;

    .line 2
    .line 3
    iget-object p0, p0, Ljjw;->c:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Lip;

    .line 6
    .line 7
    invoke-virtual {p0}, Lip;->b()V

    .line 8
    .line 9
    .line 10
    return-void
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final J(I)V
    .locals 2

    .line 1
    iget-object p0, p0, Lki;->a:Ljjw;

    .line 2
    .line 3
    iget-object v0, p0, Ljjw;->c:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lip;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, p0, p1, v1}, Lip;->g(Ljjw;ILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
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

.method public final K(ILjava/lang/Object;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lki;->a:Ljjw;

    .line 2
    .line 3
    iget-object v0, p0, Ljjw;->c:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lip;

    .line 6
    .line 7
    invoke-virtual {v0, p0, p1, p2}, Lip;->g(Ljjw;ILjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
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
