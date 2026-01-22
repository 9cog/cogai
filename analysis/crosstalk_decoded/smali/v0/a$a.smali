.class Lv0/a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv0/a;->c(Landroid/graphics/Typeface;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic e:Lv0/i$c;

.field final synthetic f:Landroid/graphics/Typeface;

.field final synthetic g:Lv0/a;


# direct methods
.method constructor <init>(Lv0/a;Lv0/i$c;Landroid/graphics/Typeface;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lv0/a$a;->g:Lv0/a;

    iput-object p2, p0, Lv0/a$a;->e:Lv0/i$c;

    iput-object p3, p0, Lv0/a$a;->f:Landroid/graphics/Typeface;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, Lv0/a$a;->e:Lv0/i$c;

    iget-object v1, p0, Lv0/a$a;->f:Landroid/graphics/Typeface;

    invoke-virtual {v0, v1}, Lv0/i$c;->b(Landroid/graphics/Typeface;)V

    return-void
.end method
