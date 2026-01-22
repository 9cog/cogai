.class Ld1/a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld1/b$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ld1/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ld1/b$a<",
        "Lx0/n;",
        ">;"
    }
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;Landroid/graphics/Rect;)V
    .locals 0

    check-cast p1, Lx0/n;

    invoke-virtual {p0, p1, p2}, Ld1/a$a;->b(Lx0/n;Landroid/graphics/Rect;)V

    return-void
.end method

.method public b(Lx0/n;Landroid/graphics/Rect;)V
    .locals 0

    invoke-virtual {p1, p2}, Lx0/n;->l(Landroid/graphics/Rect;)V

    return-void
.end method
