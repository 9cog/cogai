.class Lv0/a;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lv0/i$c;

.field private final b:Landroid/os/Handler;


# direct methods
.method constructor <init>(Lv0/i$c;Landroid/os/Handler;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lv0/a;->a:Lv0/i$c;

    iput-object p2, p0, Lv0/a;->b:Landroid/os/Handler;

    return-void
.end method

.method private a(I)V
    .locals 3

    iget-object v0, p0, Lv0/a;->a:Lv0/i$c;

    iget-object v1, p0, Lv0/a;->b:Landroid/os/Handler;

    new-instance v2, Lv0/a$b;

    invoke-direct {v2, p0, v0, p1}, Lv0/a$b;-><init>(Lv0/a;Lv0/i$c;I)V

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method private c(Landroid/graphics/Typeface;)V
    .locals 3

    iget-object v0, p0, Lv0/a;->a:Lv0/i$c;

    iget-object v1, p0, Lv0/a;->b:Landroid/os/Handler;

    new-instance v2, Lv0/a$a;

    invoke-direct {v2, p0, v0, p1}, Lv0/a$a;-><init>(Lv0/a;Lv0/i$c;Landroid/graphics/Typeface;)V

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method


# virtual methods
.method b(Lv0/h$e;)V
    .locals 1

    invoke-virtual {p1}, Lv0/h$e;->a()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p1, p1, Lv0/h$e;->a:Landroid/graphics/Typeface;

    invoke-direct {p0, p1}, Lv0/a;->c(Landroid/graphics/Typeface;)V

    goto :goto_0

    :cond_0
    iget p1, p1, Lv0/h$e;->b:I

    invoke-direct {p0, p1}, Lv0/a;->a(I)V

    :goto_0
    return-void
.end method
