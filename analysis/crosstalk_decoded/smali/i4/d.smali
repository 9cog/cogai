.class public Li4/d;
.super Lj/c;
.source "SourceFile"


# instance fields
.field private final f:I

.field private final g:I


# direct methods
.method public constructor <init>(Landroid/graphics/drawable/Drawable;II)V
    .locals 0

    invoke-direct {p0, p1}, Lj/c;-><init>(Landroid/graphics/drawable/Drawable;)V

    iput p2, p0, Li4/d;->f:I

    iput p3, p0, Li4/d;->g:I

    return-void
.end method


# virtual methods
.method public getIntrinsicHeight()I
    .locals 1

    iget v0, p0, Li4/d;->g:I

    return v0
.end method

.method public getIntrinsicWidth()I
    .locals 1

    iget v0, p0, Li4/d;->f:I

    return v0
.end method
