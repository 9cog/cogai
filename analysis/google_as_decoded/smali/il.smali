.class public final Lil;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public a:I

.field private b:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lim;->a:Lim;

    .line 5
    .line 6
    iget-boolean v1, v0, Lim;->b:Z

    .line 7
    .line 8
    iput-boolean v1, p0, Lil;->b:Z

    .line 9
    .line 10
    iget v0, v0, Lim;->c:I

    .line 11
    .line 12
    iput v0, p0, Lil;->a:I

    .line 13
    .line 14
    return-void
    .line 15
    .line 16
    .line 17
    .line 18
.end method


# virtual methods
.method public final a()Lim;
    .locals 2

    .line 1
    new-instance v0, Lim;

    .line 2
    .line 3
    iget-boolean v1, p0, Lil;->b:Z

    .line 4
    .line 5
    iget p0, p0, Lil;->a:I

    .line 6
    .line 7
    invoke-direct {v0, v1, p0}, Lim;-><init>(ZI)V

    .line 8
    .line 9
    .line 10
    return-object v0
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final b()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lil;->b:Z

    .line 3
    .line 4
    return-void
    .line 5
    .line 6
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
.end method
