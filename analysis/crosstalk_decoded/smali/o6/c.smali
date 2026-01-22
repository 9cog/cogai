.class public final Lo6/c;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:D

.field private final b:D

.field private final c:I

.field private final d:J

.field private final e:I


# direct methods
.method public constructor <init>(DDIJI)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Lo6/c;->a:D

    iput-wide p3, p0, Lo6/c;->b:D

    iput p5, p0, Lo6/c;->c:I

    iput-wide p6, p0, Lo6/c;->d:J

    iput p8, p0, Lo6/c;->e:I

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 1

    iget v0, p0, Lo6/c;->c:I

    return v0
.end method

.method public final b()D
    .locals 2

    iget-wide v0, p0, Lo6/c;->b:D

    return-wide v0
.end method

.method public final c()J
    .locals 2

    iget-wide v0, p0, Lo6/c;->d:J

    return-wide v0
.end method

.method public final d()I
    .locals 1

    iget v0, p0, Lo6/c;->e:I

    return v0
.end method

.method public final e()D
    .locals 2

    iget-wide v0, p0, Lo6/c;->a:D

    return-wide v0
.end method
