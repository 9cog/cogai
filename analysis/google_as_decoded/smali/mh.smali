.class public final Lmh;
.super Lci;
.source "PG"


# instance fields
.field public b:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lci;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Lmh;->b:I

    const v0, 0x800013

    iput v0, p0, Lmh;->a:I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Lci;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p1, 0x0

    iput p1, p0, Lmh;->b:I

    return-void
.end method

.method public constructor <init>(Landroid/view/ViewGroup$LayoutParams;)V
    .locals 0

    .line 6
    invoke-direct {p0, p1}, Lci;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    const/4 p1, 0x0

    iput p1, p0, Lmh;->b:I

    return-void
.end method

.method public constructor <init>(Landroid/view/ViewGroup$MarginLayoutParams;)V
    .locals 1

    .line 7
    invoke-direct {p0, p1}, Lci;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    const/4 v0, 0x0

    iput v0, p0, Lmh;->b:I

    .line 8
    iget v0, p1, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    iput v0, p0, Lmh;->leftMargin:I

    .line 9
    iget v0, p1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    iput v0, p0, Lmh;->topMargin:I

    .line 10
    iget v0, p1, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    iput v0, p0, Lmh;->rightMargin:I

    .line 11
    iget p1, p1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    iput p1, p0, Lmh;->bottomMargin:I

    return-void
.end method

.method public constructor <init>(Lci;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, Lci;-><init>(Lci;)V

    const/4 p1, 0x0

    iput p1, p0, Lmh;->b:I

    return-void
.end method

.method public constructor <init>(Lmh;)V
    .locals 1

    .line 4
    invoke-direct {p0, p1}, Lci;-><init>(Lci;)V

    const/4 v0, 0x0

    iput v0, p0, Lmh;->b:I

    .line 5
    iget p1, p1, Lmh;->b:I

    iput p1, p0, Lmh;->b:I

    return-void
.end method
