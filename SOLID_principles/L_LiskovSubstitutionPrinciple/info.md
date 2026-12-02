A child class must work anywhere its parent works, with no surprises.


We should not give surprises from child classes. 

For example penguin.fly crashes if fly is in bird. Because not necesserily all birds can fly. So this is a bad class. Keep them saperate. Or calculating area of a shape from a same class or formula is wrong. 

if we set height and width of a reactangle using resize method then we should use that also for a square. 


-- A child must keep every promise its parent made.

Red flag --> throw new UnsupportedOperationException() or an empty override.
