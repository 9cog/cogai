.class final Lp7/b$d;
.super Lp7/b;
.source "SourceFile"

# interfaces
.implements Ljava/util/RandomAccess;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lp7/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lp7/b<",
        "TE;>;",
        "Ljava/util/RandomAccess;"
    }
.end annotation


# instance fields
.field private final f:Lp7/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp7/b<",
            "TE;>;"
        }
    .end annotation
.end field

.field private final g:I

.field private h:I


# direct methods
.method public constructor <init>(Lp7/b;II)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp7/b<",
            "+TE;>;II)V"
        }
    .end annotation

    const-string v0, "list"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lp7/b;-><init>()V

    iput-object p1, p0, Lp7/b$d;->f:Lp7/b;

    iput p2, p0, Lp7/b$d;->g:I

    sget-object v0, Lp7/b;->e:Lp7/b$a;

    invoke-virtual {p1}, Lp7/a;->size()I

    move-result p1

    invoke-virtual {v0, p2, p3, p1}, Lp7/b$a;->c(III)V

    sub-int/2addr p3, p2

    iput p3, p0, Lp7/b$d;->h:I

    return-void
.end method


# virtual methods
.method public g()I
    .locals 1

    iget v0, p0, Lp7/b$d;->h:I

    return v0
.end method

.method public get(I)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TE;"
        }
    .end annotation

    sget-object v0, Lp7/b;->e:Lp7/b$a;

    iget v1, p0, Lp7/b$d;->h:I

    invoke-virtual {v0, p1, v1}, Lp7/b$a;->a(II)V

    iget-object v0, p0, Lp7/b$d;->f:Lp7/b;

    iget v1, p0, Lp7/b$d;->g:I

    add-int/2addr v1, p1

    invoke-virtual {v0, v1}, Lp7/b;->get(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
