.class Lv0/h$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv0/h;->e(Landroid/content/Context;Lv0/g;Lv0/a;II)Landroid/graphics/Typeface;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Lv0/h$e;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Ljava/lang/String;

.field final synthetic b:Landroid/content/Context;

.field final synthetic c:Lv0/g;

.field final synthetic d:I


# direct methods
.method constructor <init>(Ljava/lang/String;Landroid/content/Context;Lv0/g;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lv0/h$a;->a:Ljava/lang/String;

    iput-object p2, p0, Lv0/h$a;->b:Landroid/content/Context;

    iput-object p3, p0, Lv0/h$a;->c:Lv0/g;

    iput p4, p0, Lv0/h$a;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Lv0/h$e;
    .locals 4

    iget-object v0, p0, Lv0/h$a;->a:Ljava/lang/String;

    iget-object v1, p0, Lv0/h$a;->b:Landroid/content/Context;

    iget-object v2, p0, Lv0/h$a;->c:Lv0/g;

    iget v3, p0, Lv0/h$a;->d:I

    invoke-static {v0, v1, v2, v3}, Lv0/h;->c(Ljava/lang/String;Landroid/content/Context;Lv0/g;I)Lv0/h$e;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lv0/h$a;->a()Lv0/h$e;

    move-result-object v0

    return-object v0
.end method
