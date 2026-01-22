.class Lo0/h$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo0/h;->F(Lo0/i;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Lo0/i;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Lo0/h;


# direct methods
.method constructor <init>(Lo0/h;)V
    .locals 0

    iput-object p1, p0, Lo0/h$a;->a:Lo0/h;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lo0/i;Lo0/i;)I
    .locals 0

    iget p1, p1, Lo0/i;->c:I

    iget p2, p2, Lo0/i;->c:I

    sub-int/2addr p1, p2

    return p1
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    check-cast p1, Lo0/i;

    check-cast p2, Lo0/i;

    invoke-virtual {p0, p1, p2}, Lo0/h$a;->a(Lo0/i;Lo0/i;)I

    move-result p1

    return p1
.end method
